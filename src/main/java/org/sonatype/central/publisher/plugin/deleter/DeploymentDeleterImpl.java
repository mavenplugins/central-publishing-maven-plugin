/*
 * Copyright (c) 2022-present Sonatype, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.sonatype.central.publisher.plugin.deleter;

import org.sonatype.central.publisher.client.PublisherClient;
import org.sonatype.central.publisher.client.PublisherClientFactory;
import org.sonatype.central.publisher.client.model.DeploymentApiResponse;
import org.sonatype.central.publisher.client.model.DeploymentState;
import org.sonatype.central.publisher.plugin.exceptions.DeploymentDeleteFailedException;
import org.sonatype.central.publisher.plugin.model.DeleteDeploymentRequest;

import org.codehaus.plexus.component.annotations.Component;
import org.codehaus.plexus.component.annotations.Requirement;
import org.codehaus.plexus.logging.AbstractLogEnabled;

import static java.lang.String.format;

@Component(role = DeploymentDeleter.class)
public class DeploymentDeleterImpl
    extends AbstractLogEnabled
    implements DeploymentDeleter
{
  @Requirement
  private PublisherClient publisherClient;

  @SuppressWarnings("unused") // used via reflection by Plexus
  public DeploymentDeleterImpl() {
  }

  DeploymentDeleterImpl(final PublisherClient publisherClient) {
    this.publisherClient = publisherClient != null ? publisherClient : PublisherClientFactory.createPublisherClient();
  }

  @Override
  public void deleteDeployment(DeleteDeploymentRequest deleteDeploymentRequest) {
    if (getLogger() != null) {
      getLogger().info("Going to delete deployment " + deleteDeploymentRequest.getDeploymentId());
    }

    try {
      // Re-check state to avoid deleting once publishing already started.
      final DeploymentApiResponse status = publisherClient.status(deleteDeploymentRequest.getDeploymentId());
      if (status != null && status.getDeploymentState() == DeploymentState.VALIDATED) {
        publisherClient.delete(
            deleteDeploymentRequest.getDeploymentId());

        if (getLogger() != null) {
          getLogger().info(
              format("Deleted deployment successfully, deployment name: %s, deploymentId: %s.",
                  deleteDeploymentRequest.getDeploymentName(), deleteDeploymentRequest.getDeploymentId()));
        }
      }
      else {
        if (getLogger() != null) {
          getLogger().info(format(
              "Skipping delete for deployment %s as state is now %s (expected VALIDATED).",
              deleteDeploymentRequest.getDeploymentId(),
              status != null ? status.getDeploymentState() : "unknown"));
        }
      }
    }
    catch (Exception e) {
      if (getLogger() != null) {
        getLogger().error(format("Unable to delete deployment name: %s, deploymentId: %s",
            deleteDeploymentRequest.getDeploymentName(), deleteDeploymentRequest.getDeploymentId()), e);
      }

      throw new DeploymentDeleteFailedException(deleteDeploymentRequest);
    }
  }
}
