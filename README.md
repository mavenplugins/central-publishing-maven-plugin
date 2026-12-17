# Central Publishing Maven Plugin

<!-- Badges Section -->
[![shield_license]][license_file]
![Maven Versions](https://img.shields.io/badge/Maven_Versions-3.9.16_--_3.10.0-blue?logo=apachemaven)
[![build_and_deploy_state]][build_and_deploy_action]
![release_version]
[![snapshot_version]][snapshot_metadata_file]

---

A Maven plugin for publishing components to [Maven Central](https://central.sonatype.com) through the Central Portal.
It bundles the artifacts of a build, uploads the bundle to the Central Portal and, optionally, waits for it to be
validated or published. For full Maven Sentral publishing documentation see
[Publish via the Central Portal](https://central.sonatype.org/register/central-portal/).

- [This Fork](#this-fork)
- [Usage](#usage)
- [Compatibility](#compatibility)
- [Development](#development)
- [The Fine Print](#the-fine-print)

## This Fork

> [!NOTE]
> This is a fork of the original [Sonatype Community central-publishing-maven-plugin repo](https://github.com/sonatype-nexus-community/central-publishing-maven-plugin).<br>
> It has a different groupId `io.github.mavenplugins`.<br>
>
> Please refer to [Release Notes](https://github.com/mavenplugins/central-publishing-maven-plugin/releases) for change log vs. the original Sonatype managed plugin.

Mid term this fork is intended to get archived as soon as the following features are taken over by that Sonatype Community maintained public repo:

  - `dropValidated` configuration option.
  - Logging enhancement for SNAPSHOT publishing.
  - Plugin documentation published following the [Apache Maven Guide to the Plugin Documentation Standard](https://maven.apache.org/guides/development/guide-plugin-documentation.html).
  - Vulnerabilities continuously monitored and according pull requests created in an automated way (e.g. GitHub Dependabot).
  - Release notes created with support of [release-drafter](https://github.com/release-drafter/release-drafter).

:green_heart: **Contribution welcome** :green_heart: to create according pull requests on the [Original Repository](https://github.com/sonatype-nexus-community/central-publishing-maven-plugin).

## Usage

Add the plugin to your project with `<extensions>true</extensions>` and configure the server id that holds your Central
Portal user token in `settings.xml`:

```xml

<plugin>
    <groupId>io.github.mavenplugins</groupId>
    <artifactId>central-publishing-maven-plugin</artifactId>
    <version>VERSION</version>
    <extensions>true</extensions>
    <configuration>
        <publishingServerId>central</publishingServerId>
    </configuration>
</plugin>
```

Then run `mvn deploy`. See the
[plugin documentation](https://mavenplugins.github.io/central-publishing-maven-plugin/) for all configuration options,
including `autoPublish`, `waitUntil`, `checksums`, `excludeArtifacts` and snapshot publishing.

## Compatibility

| Maven  | Status                                                                        |
|--------|-------------------------------------------------------------------------------|
| 3.9.x  | Supported                                                                     |
| 3.10.x | Supported from `1.4.0` (`0.12.0` of the original Sonatype Community plugin) |
| 4.x    | **Not yet supported.** See the note below.                                    |

When the plugin is used with `<extensions>true</extensions>`, it replaces the `maven-deploy-plugin` bindings at runtime.
This is known to **not work on Maven 4**: the build can finish successfully without publishing anything. 
See https://github.com/sonatype-nexus-community/central-publishing-maven-plugin/issues/7.

## Changelog

See [Release Notes](https://github.com/mavenplugins/central-publishing-maven-plugin/releases)

## Development

See [CONTRIBUTING.md](./CONTRIBUTING.md) for details.

## The Fine Print

Remember:

This project is part of the [Sonatype Nexus Community](https://github.com/sonatype-nexus-community) organization, which
is not officially supported by Sonatype. Please review the latest pull requests, issues, and commits to understand this
project's readiness for contribution and use.

* File suggestions and requests on this repo through GitHub Issues, so that the community can pitch in
* Use or contribute to this project according to your organization's policies and your own risk tolerance
* Don't file Sonatype support tickets related to this project— it won't reach the right people that way

Last but not least of all - have fun!

<!-- Links Section -->

[shield_license]: https://img.shields.io/github/license/sonatype-nexus-community/central-publishing-maven-plugin?logo=open%20source%20initiative&logoColor=white "license"

[license_file]: https://github.com/sonatype-nexus-community/central-publishing-maven-plugin/blob/main/LICENSE

[build_and_deploy_state]: https://github.com/mavenplugins/central-publishing-maven-plugin/actions/workflows/build_and_deploy.yml/badge.svg

[build_and_deploy_action]: https://github.com/mavenplugins/central-publishing-maven-plugin/actions/workflows/build_and_deploy.yml

[release_version]: https://img.shields.io/maven-central/v/io.github.mavenplugins/central-publishing-maven-plugin?label=Maven%20Central%20Release

[snapshot_version]: https://img.shields.io/badge/dynamic/xml?label=Maven%20Central%20Snapshot&color=orange&url=https%3A%2F%2Fcentral.sonatype.com%2Frepository%2Fmaven-snapshots%2Fio%2Fgithub%2Fmavenplugins%2Fcentral-publishing-maven-plugin%2Fmaven-metadata.xml&query=concat(%27v%27%2C%20string((%2Fmetadata%2Fversioning%2Fversions%2Fversion%5B%20%20%20substring(.%2C%20string-length(.)%20-%208)%20%3D%20%27-SNAPSHOT%27%20%20%20and%20contains(substring-before(.%2C%20%27-SNAPSHOT%27)%2C%20%27.%27)%20%20%20and%20string-length(translate(substring-before(.%2C%20%27-SNAPSHOT%27)%2C%20%270123456789.%27%2C%20%27%27))%20%3D%200%20%5D)%5Blast()%5D))

[snapshot_metadata_file]: https://central.sonatype.com/repository/maven-snapshots/io/github/mavenplugins/central-publishing-maven-plugin/maven-metadata.xml