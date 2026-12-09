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
package org.sonatype.central.publisher.client.httpclient;

import java.io.IOException;
import java.util.Map;

import org.sonatype.central.publisher.client.httpclient.auth.AuthProvider;

import org.apache.hc.client5.http.HttpResponseException;

import static java.lang.String.format;
import static org.sonatype.central.publisher.client.PublisherConstants.DELETE_ENDPOINT_URL;
import static org.sonatype.central.publisher.client.httpclient.PublisherHttpClient.sendRequest;
import static org.sonatype.central.publisher.client.httpclient.RequestType.DELETE;
import static org.sonatype.central.publisher.client.httpclient.utils.HttpResponseUtil.toContentString;

public class DeletePublisherEndpoint
{
  public void call(
      final String baseUrl,
      final AuthProvider authProvider,
      final Map<String, String> params,
      final String deploymentId)
  {
    try {
      sendRequest(authProvider, baseUrl + format(DELETE_ENDPOINT_URL, deploymentId), params, null, DELETE);
    }
    catch (HttpResponseException e) {
      throw new RuntimeException("Cannot delete deployment. Response status code: "
          + e.getStatusCode()
          + " response message: "
          + toContentString(e));
    }
    catch (IOException e) {
      throw new RuntimeException("Invalid request. " + e.getMessage());
    }
  }
}
