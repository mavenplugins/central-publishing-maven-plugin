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
package org.sonatype.central.publisher.plugin.model;

/**
 * Simple class to wrap common request values for requesting to delete a Deployment.
 */
public class DeleteDeploymentRequest
{
  private final String deploymentId;

  private final String deploymentName;

  public DeleteDeploymentRequest(String deploymentId, String deploymentName) {
    this.deploymentId = deploymentId;
    this.deploymentName = deploymentName;
  }

  public String getDeploymentId() {
    return deploymentId;
  }

  public String getDeploymentName() {
    return deploymentName;
  }
}
