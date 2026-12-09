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
package org.sonatype.central.publisher;

import org.apache.commons.lang3.SystemUtils;
import org.junit.Before;

public abstract class AbstractEndpointTest
{

  public static final String JAVAX_NET_SSL_TRUSTSTORE_PROPNAME = "javax.net.ssl.trustStore";

  public static final String JAVAX_NET_SSL_TRUSTSTORE_TYPE_PROPNAME = "javax.net.ssl.trustStoreType";

  public static final String WINDOWS_TRUSTSTORE_TYPE = "Windows-ROOT";

  @Before
  public void setUp() {
    if (SystemUtils.IS_OS_WINDOWS
        && System.getProperty(JAVAX_NET_SSL_TRUSTSTORE_PROPNAME) == null
        && System.getProperty(JAVAX_NET_SSL_TRUSTSTORE_TYPE_PROPNAME) == null) {
      System.setProperty(JAVAX_NET_SSL_TRUSTSTORE_TYPE_PROPNAME, WINDOWS_TRUSTSTORE_TYPE);
    }
  }
}
