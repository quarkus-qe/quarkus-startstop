package io.quarkus.ts.startstop.utils;

import java.util.regex.Pattern;

/**
 * Whitelists errors in log files.
 */
public enum WhitelistLogLines {
    JAKARTA_REST_MINIMAL(new Pattern[]{
            // Some artifacts names...
            Pattern.compile(".*maven-error-diagnostics.*"),
            Pattern.compile(".*errorprone.*"),
            // https://github.com/quarkusio/quarkus/pull/28810
            Pattern.compile(".*Stream is closed, ignoring and trying to continue.*"),
            // arquillian-bom has wrong sha1 and md5sum, discussed with jfang who uploaded it, there is nothing he can do about it
            Pattern.compile(".*Checksum validation failed, expected 2811ba27a71a8bda0602161ffe2f6e1429da8068 but is 36257165a0945753efb3f9d473d86c6f4c6c6f6e.*"),
            Pattern.compile(".*Could not validate integrity of download from https://repo.maven.apache.org/maven2/org/jboss/arquillian/arquillian-bom/1.7.0.Final/arquillian-bom-1.7.0.Final.pom.*"),
            Pattern.compile(".*org.eclipse.aether.util.concurrency.RunnableErrorForwarder.*"),
            // netty 4 which doesn't have the relevant native config in the lib. See https://github.com/netty/netty/pull/13596
            Pattern.compile(".*Warning: Please re-evaluate whether any experimental option is required, and either remove or unlock it\\..*"),
            Pattern.compile(".*Warning: The option '-H:ReflectionConfigurationResources=META-INF/native-image/io\\.netty/netty-transport/reflection-config\\.json' is experimental and must be enabled via.*"),
            Pattern.compile(".*Unrecognized configuration property quarkus.version provided.*"),
            ///////////////////////
            // OpenJDK 25 support
            ///////////////////////
            // - Jansi
            Pattern.compile(".*WARNING: A restricted method in java\\.lang\\.System has been called.*"),
            Pattern.compile(".*WARNING: java\\.lang\\.System::load has been called by org\\.fusesource\\.jansi\\.internal\\.JansiLoader in an unnamed module.*"),
            Pattern.compile(".*WARNING: Use --enable-native-access=ALL-UNNAMED to avoid a warning for callers in this module.*"),
            Pattern.compile(".*WARNING: Restricted methods will be blocked in a future release unless native access is enabled.*"),
            // - Guava
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset has been called by com\\.google\\.common\\.util\\.concurrent\\.AbstractFuture\\$UnsafeAtomicHelper.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.common\\.util\\.concurrent\\.AbstractFuture\\$UnsafeAtomicHelper.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset will be removed in a future release.*"),
            // - Netty
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::allocateMemory has been called by io\\.netty\\.util\\.internal\\.PlatformDependent0\\$2.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class io\\.netty\\.util\\.internal\\.PlatformDependent0\\$2.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::allocateMemory will be removed in a future release.*"),
            // guice (maven 3.9.11)
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::staticFieldBase has been called by com\\.google\\.inject\\.internal\\.aop\\.HiddenClassDefiner.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.inject\\.internal\\.aop\\.HiddenClassDefiner.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::staticFieldBase will be removed in a future release.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/51990#issuecomment-3846976974 is fixed
            Pattern.compile(".*The Maven extensions for the Quarkus Maven plugin are not enabled for this build.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/41016#issuecomment-3847062608 is fixed
            Pattern.compile(".*Option 'DynamicProxyConfigurationResources' is deprecated and might be removed in a future release.*"),
            // https://github.com/quarkusio/quarkus/issues/57727
            Pattern.compile(".*Artifact.*does not have a defined module name.*"),
            // https://github.com/quarkusio/quarkus/issues/59427
            Pattern.compile(".*Unknown module: io.vertx.core.*"),
            Pattern.compile(".*Unknown module: io.quarkus.resteasy.reactive.client.*"),
    }),
    FULL_MICROPROFILE(new Pattern[]{
            // Some artifacts names...
            Pattern.compile(".*maven-error-diagnostics.*"),
            Pattern.compile(".*errorprone.*"),
            // Well, the RestClient demo probably should do some cleanup before shutdown...?
            Pattern.compile(".*Closing a class org.jboss.resteasy.client.jaxrs.engines.ApacheHttpClient.*"),
            // https://github.com/quarkusio/quarkus/pull/28810
            Pattern.compile(".*Stream is closed, ignoring and trying to continue.*"),
            // GH Action runners are slow, graceful shutdown is not guaranteed on Quarkus
            // RESTEASY004687: Closing a class org.jboss.resteasy.client.jaxrs.engines.ManualClosingApacheHttpClient43Engine$CleanupAction instance for you.
            Pattern.compile(".*RESTEASY004687: Closing a class.*CleanupAction.*"),
            // netty 4 which doesn't have the relevant native config in the lib. See https://github.com/netty/netty/pull/13596
            Pattern.compile(".*Warning: Please re-evaluate whether any experimental option is required, and either remove or unlock it\\..*"),
            Pattern.compile(".*Warning: The option '-H:ReflectionConfigurationResources=META-INF/native-image/io\\.netty/netty-transport/reflection-config\\.json' is experimental and must be enabled via.*"),
            Pattern.compile(".*Unrecognized configuration property quarkus.version provided.*"),
            ///////////////////////
            // OpenJDK 25 support
            ///////////////////////
            // - Jansi
            Pattern.compile(".*WARNING: A restricted method in java\\.lang\\.System has been called.*"),
            Pattern.compile(".*WARNING: java\\.lang\\.System::load has been called by org\\.fusesource\\.jansi\\.internal\\.JansiLoader in an unnamed module.*"),
            Pattern.compile(".*WARNING: Use --enable-native-access=ALL-UNNAMED to avoid a warning for callers in this module.*"),
            Pattern.compile(".*WARNING: Restricted methods will be blocked in a future release unless native access is enabled.*"),
            // - Guava
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset has been called by com\\.google\\.common\\.util\\.concurrent\\.AbstractFuture\\$UnsafeAtomicHelper.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.common\\.util\\.concurrent\\.AbstractFuture\\$UnsafeAtomicHelper.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset will be removed in a future release.*"),
            // - Netty
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::allocateMemory has been called by io\\.netty\\.util\\.internal\\.PlatformDependent0\\$2.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class io\\.netty\\.util\\.internal\\.PlatformDependent0\\$2.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::allocateMemory will be removed in a future release.*"),
            // guice (maven 3.9.11)
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::staticFieldBase has been called by com\\.google\\.inject\\.internal\\.aop\\.HiddenClassDefiner.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.inject\\.internal\\.aop\\.HiddenClassDefiner.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::staticFieldBase will be removed in a future release.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/51990#issuecomment-3846976974 is fixed
            Pattern.compile(".*The Maven extensions for the Quarkus Maven plugin are not enabled for this build.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/41016#issuecomment-3847062608 is fixed
            Pattern.compile(".*Option 'DynamicProxyConfigurationResources' is deprecated and might be removed in a future release.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/55855 is fixed
            Pattern.compile(".*OpenTelemetry API usage issue detected.*"),
            // https://github.com/quarkusio/quarkus/issues/57727
            Pattern.compile(".*Artifact.*does not have a defined module name.*"),
            // Needed due to new warning when opentelemetry and micrometer are active and used together
            Pattern.compile(".*Redundant metrics collection detected.*"),
            Pattern.compile(".*This Gauge has been already registered.*"),
            // https://github.com/quarkusio/quarkus/issues/59427
            Pattern.compile(".*Unknown module: io.vertx.core.*"),
            Pattern.compile(".*Unknown module: io.quarkus.resteasy.reactive.client.*"),

    }),
    GENERATED_SKELETON(new Pattern[]{
            // Harmless warning
            Pattern.compile(".*The Agroal dependency is present but no JDBC datasources have been defined.*"),
            Pattern.compile(".*The Datasource Reactive dependency is present but no Reactive datasources have been defined.*"),
            // Due to our not exactly accurate application.properties, these expected warnings occur...
            Pattern.compile(".*Unrecognized configuration property (" +
                    "quarkus.oidc.auth-server-url|" +
                    "quarkus.oidc.client-id|" +
                    "quarkus.oidc-client.auth-server-url|" +
                    "quarkus.oidc-client.client-id|" +
                    "quarkus.oidc-client.token-path|" +
                    "quarkus.oidc-client.discovery-enabled|" +
                    "quarkus.smallrye-jwt.enabled|" +
                    "quarkus.devservices.enabled|" +
                    ") provided.*"),
            // Some artifacts names...
            Pattern.compile(".*maven-error-diagnostics.*"),
            Pattern.compile(".*errorprone.*"),
            Pattern.compile(".*error_prone_annotations.*"),
            Pattern.compile(".*No WebJars or mvnpm jars were found in the project.*"),
            // kubernetes-client tries to configure client from service account
            Pattern.compile(".*Error reading service account token from.*"),
            // We have disabled the Quarkus Registry Client (-DquarkusRegistryClient=false)
            Pattern.compile(".*The extension catalog will be narrowed to.*"),
            // registry.quarkus.io SNAPSHOT metadata integrity validation warnings https://github.com/quarkusio/quarkus/issues/57222
            Pattern.compile(".*Could not validate integrity of download from https://registry.quarkus.io/maven/.*"),
            // Whitelist registry conflict warning appearing in CI environment testing RHBQ versions
            Pattern.compile(".*The following registries were configured as exclusive providers of the.*"),
            // comes with https://github.com/quarkusio/quarkus/pull/20182
            Pattern.compile(".*Hibernate ORM is disabled because no JPA entities were found.*"),
            Pattern.compile(".*Hibernate Reactive is disabled because no JPA entities were found.*"),
            // comes with https://github.com/quarkusio/quarkus/pull/19969 https://github.com/quarkusio/quarkus/pull/26868 https://github.com/quarkusio/quarkus/pull/27811
            Pattern.compile(".*OIDC Server is not available.*"),
            Pattern.compile(".*localhost:6661.*"),
            // Attempted to read Testcontainers configuration file at file:/home/runner/.testcontainers.properties but the file was not found.
            Pattern.compile(".*Attempted to read Testcontainers configuration file at.*"),
            // 2021-12-23 12:57:02,610 WARN  [org.apa.kaf.cli.NetworkClient] (smallrye-kafka-consumer-thread-0) [Consumer clientId=kafka-consumer-uppercase-in, groupId=code-with-quarkus] Connection to node -1 (localhost/127.0.0.1:9092) could not be established. Broker may not be available.
            Pattern.compile(".*org.apa.kaf.cli.NetworkClient.*"),
            Pattern.compile(".*org.apache.kafka.clients.NetworkClient.*"),
            Pattern.compile(".*SRMSG18216: No `group.id` set in the configuration, generate a random id:.*"),
            // Kafka codestart without dev service enabled is not super stable in reload scenario
            Pattern.compile(".*SRMSG18212: Message.*was not sent to Kafka topic.*nacking message.*"),
            Pattern.compile(".*SRMSG18206: Unable to write to Kafka from channel.*"),
            Pattern.compile(".*io.smallrye.mutiny.subscription.MultiSubscriber.onError\\(MultiSubscriber.java.*"),
            // https://github.com/quarkusio/quarkus/pull/28810
            Pattern.compile(".*Stream is closed, ignoring and trying to continue.*"),
            // https://github.com/quarkusio/quarkus/pull/28654
            Pattern.compile(".*Using legacy gRPC support with a separate HTTP server instance. This is the current default to maintain compatibility.*"),
            // Full stack trace switch enabled for dev mode command
            Pattern.compile(".*Error stacktraces are turned on.*"),
            // arquillian-bom has wrong sha1 and md5sum, discussed with jfang who uploaded it, there is nothing he can do about it
            Pattern.compile(".*Checksum validation failed, expected 2811ba27a71a8bda0602161ffe2f6e1429da8068 but is 36257165a0945753efb3f9d473d86c6f4c6c6f6e.*"),
            Pattern.compile(".*Could not validate integrity of download from https://repo.maven.apache.org/maven2/org/jboss/arquillian/arquillian-bom/1.7.0.Final/arquillian-bom-1.7.0.Final.pom.*"),
            Pattern.compile(".*org.eclipse.aether.util.concurrency.RunnableErrorForwarder.*"),
            ///////////////////////
            // OpenJDK 25 support
            ///////////////////////
            // - Jansi
            Pattern.compile(".*WARNING: A restricted method in java\\.lang\\.System has been called.*"),
            Pattern.compile(".*WARNING: java\\.lang\\.System::load has been called by org\\.fusesource\\.jansi\\.internal\\.JansiLoader in an unnamed module.*"),
            Pattern.compile(".*WARNING: Use --enable-native-access=ALL-UNNAMED to avoid a warning for callers in this module.*"),
            Pattern.compile(".*WARNING: Restricted methods will be blocked in a future release unless native access is enabled.*"),
            // - Guava
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset has been called by com\\.google\\.common\\.util\\.concurrent\\.AbstractFuture\\$UnsafeAtomicHelper.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.common\\.util\\.concurrent\\.AbstractFuture\\$UnsafeAtomicHelper.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset will be removed in a future release.*"),
            // - Netty
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::allocateMemory has been called by io\\.netty\\.util\\.internal\\.PlatformDependent0\\$2.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class io\\.netty\\.util\\.internal\\.PlatformDependent0\\$2.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::allocateMemory will be removed in a future release.*"),
            // - GRPC
            Pattern.compile(".*WARNING: A terminally deprecated method in sun\\.misc\\.Unsafe has been called.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::arrayBaseOffset has been called by com\\.google\\.protobuf\\.UnsafeUtil\\$MemoryAccessor.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.protobuf\\.UnsafeUtil\\$MemoryAccessor.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::arrayBaseOffset will be removed in a future release.*"),
            // Add-opens via smallrye process and GRPC
            Pattern.compile(".*\\[WARNING\\] \\[io\\.smallrye\\.common\\.process\\] SRCOM05000: Command.*"),
            // Undertow
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::objectFieldOffset has been called by io\\.undertow\\.util\\.FastConcurrentDirectDeque\\$Node.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class io\\.undertow\\.util\\.FastConcurrentDirectDeque\\$Node.*"),
            // JNA
            Pattern.compile(".*WARNING: A restricted method in java\\.lang\\.System has been called.*"),
            Pattern.compile(".*WARNING: java\\.lang\\.System::load has been called by com\\.sun\\.jna\\.Native in an unnamed module.*"),
            Pattern.compile(".*WARNING: Use --enable-native-access=ALL-UNNAMED to avoid a warning for callers in this module.*"),
            Pattern.compile(".*WARNING: Restricted methods will be blocked in a future release unless native access is enabled.*"),
            // guice (maven 3.9.11)
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::staticFieldBase has been called by com\\.google\\.inject\\.internal\\.aop\\.HiddenClassDefiner.*"),
            Pattern.compile(".*WARNING: Please consider reporting this to the maintainers of class com\\.google\\.inject\\.internal\\.aop\\.HiddenClassDefiner.*"),
            Pattern.compile(".*WARNING: sun\\.misc\\.Unsafe::staticFieldBase will be removed in a future release.*"),
            // Remove when https://github.com/quarkusio/quarkus/issues/51556 is fixed
            Pattern.compile(".*Unrecognized configuration property quarkus.messaging.incoming.words-in.auto.offset.reset provided.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/51990#issuecomment-3846976974 is fixed
            Pattern.compile(".*The Maven extensions for the Quarkus Maven plugin are not enabled for this build.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/41016#issuecomment-3847062608 is fixed
            Pattern.compile(".*Option 'DynamicProxyConfigurationResources' is deprecated and might be removed in a future release.*"),
            // Needed because of early init of infinispan-client done in https://github.com/quarkusio/quarkus/pull/52142
            Pattern.compile(".*ISPN004001: Could not find 'hotrod-client.properties' file in classpath, using defaults.*"),
            Pattern.compile(".*Unrecognized configuration property quarkus.infinispan-client.hosts provided.*"),
            Pattern.compile(".*Unrecognized configuration property quarkus.infinispan-client.username provided.*"),
            // TODO remove this when https://github.com/quarkiverse/quarkus-mcp-server/issues/641 is fixed
            Pattern.compile(".*Cross-Origin Resource Sharing \\(CORS\\) filter must be enabled for Streamable HTTP MCP server endpoints.*"),
            // GH Actions Windows runners and Netty DNS config warning
            Pattern.compile(".*DefaultDnsServerAddressStreamProvider.*Google Public DNS as a fallback.*"),
            // CSD jenkins include env property JAVA_TOOL_OPTIONS: -Dmaven.ext.class.path=... which gets picket by protobuf
            // but the property itself is on different line, so cannot be checked for
            Pattern.compile(".*com.google.protobuf-protoc.*completed but logged errors.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/55835 is fixed
            Pattern.compile(".*A restricted method in java.lang.foreign.Linker has been called.*"),
            Pattern.compile(".*java.lang.foreign.Linker::downcallHandle has been called by org.aesh.terminal.tty.impl.LibC in an unnamed module.*"),
            // TODO remove this when https://github.com/quarkusio/quarkus/issues/55855 is fixed
            Pattern.compile(".*OpenTelemetry API usage issue detected.*"),
            // stacktrace line is falsely marked as an error log entry because the .onError() method gets picked by warnErrorDetectionPattern
            Pattern.compile(".*onError.*"),
            // https://github.com/quarkusio/quarkus/issues/57200
            Pattern.compile(".*restricted method in java.lang.foreign.SymbolLookup.*"),
            Pattern.compile(".*java.lang.foreign.SymbolLookup::libraryLookup has been called by org.aesh.terminal.tty.impl.WinConsoleNative.*"),
            Pattern.compile(".*WARNING: Use --enable-native-access=ALL-UNNAMED to avoid a warning for callers in this module.*"),
            Pattern.compile(".*WARNING: Restricted methods will be blocked in a future release unless native access is enabled.*"),
            // todo remove when https://redhat.atlassian.net/browse/QUARKUS-9314 is fixed
            Pattern.compile(".*CycloneDxSbomGenerator] Failed to resolve the effective model of the bundled component.*"),
            // https://github.com/quarkusio/quarkus/issues/57727
            Pattern.compile(".*Artifact.*does not have a defined module name.*"),
            // https://github.com/quarkusio/quarkus/issues/58780
            Pattern.compile(".*Detected a split package usage which is considered a bad practice and should be avoide.*"),
            // https://github.com/quarkusio/quarkus/issues/59084
            Pattern.compile(".*Could not remove configured resources from the following artifacts.*HttpClient\\$Factory.*"),
            // Needed as devservices are disabled so Opentelemetry can't connect to export (Jaeger) instance
            Pattern.compile(".*Failed to export logs. The request could not be executed. Full error message: Connection refuse.*"),
            Pattern.compile(".*Failed to export metrics. The request could not be executed. Full error message: Connection refused.*"),
            // Needed due to new warning when opentelemetry and micrometer are active and used together
            Pattern.compile(".*Redundant metrics collection detected.*"),
            Pattern.compile(".*This Gauge has been already registered.*"),
            Pattern.compile(".*Too many log messages detected. Will only log 1 time\\(s\\) per minute from now on.*"),
    }),
    // Quarkus is not being gratefully shutdown in Windows when running in Dev mode.
    // Reported by https://github.com/quarkusio/quarkus/issues/14647.
    WINDOWS_DEV_MODE_ERRORS(new Pattern[]{
            Pattern.compile(".*Re-run Maven using the -X switch to enable full debug logging.*"),
            Pattern.compile(".*For more information about the errors and possible solutions, please read the following articles.*"),
            Pattern.compile(".*Failed to run: Dev mode process did not complete successfully.*"),
            Pattern.compile(".*http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException.*"),
            Pattern.compile(".*To see the full stack trace of the errors, re-run Maven with the -e switch.*"),
            Pattern.compile("\\[ERROR\\] *"),
            // GH Actions runners are sometimes slow
            Pattern.compile("\\[io.ver.cor.imp.BlockedThreadChecker\\] (vertx-blocked-thread-checker) Thread.*has been blocked for.*"),
    });

    // Depending to the OS and also on the Quarkus extensions, the Native build might print some warnings about duplicate entries
    private static final Pattern COMMON_SLF4J_API_DEPENDENCY_TREE = Pattern.compile(".*org.slf4j:slf4j-api:jar.*");
    private static final Pattern COMMON_SLF4J_JBOSS_LOGMANAGER_DEPENDENCY_TREE = Pattern.compile(".*org.jboss.slf4j:slf4j-jboss-logmanager:jar.*");
    private static final Pattern WARNING_MISSING_OBJCOPY_NATIVE = Pattern.compile(".*objcopy executable not found in PATH.*");
    private static final Pattern WARNING_MISSING_OBJCOPY_RESULT_NATIVE = Pattern.compile(".*That also means that resulting native executable is larger as it embeds the debug symbols..*");
    private static final Pattern XML_APIS_RELOCATED = Pattern.compile(".*The artifact xml-apis:xml-apis:jar:2.0.2 has been relocated to xml-apis:xml-apis:jar:1.0.b2.*");
    private static final Pattern WARNING_SYS_MODULE_PATH = Pattern.compile(".*\\[WARNING\\] system modules path not set in conjunction with -source \\d+");

    public final Pattern[] errs;

    WhitelistLogLines(Pattern[] errs) {
        this.errs = errs;
    }

    public final Pattern[] platformErrs() {
        switch (OS.current()) {
            case MAC:
                return new Pattern[] {
                        XML_APIS_RELOCATED,
                        COMMON_SLF4J_API_DEPENDENCY_TREE,
                        COMMON_SLF4J_JBOSS_LOGMANAGER_DEPENDENCY_TREE,
                        WARNING_MISSING_OBJCOPY_NATIVE,
                        WARNING_MISSING_OBJCOPY_RESULT_NATIVE,
                        // https://github.com/netty/netty/issues/11020
                        Pattern.compile(".*Can not find io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider in the classpath, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS.*"),
                        WARNING_SYS_MODULE_PATH
                };
            case WINDOWS:
                return new Pattern[] {
                        XML_APIS_RELOCATED,
                        COMMON_SLF4J_API_DEPENDENCY_TREE,
                        COMMON_SLF4J_JBOSS_LOGMANAGER_DEPENDENCY_TREE,
                        WARNING_MISSING_OBJCOPY_NATIVE,
                        WARNING_MISSING_OBJCOPY_RESULT_NATIVE,
                        // Randomly prints some SLF4J traces. Reported by https://github.com/quarkusio/quarkus/issues/16896
                        Pattern.compile(".*SLF4J:.*"),
                        WARNING_SYS_MODULE_PATH
                };
            case LINUX:
            	return new Pattern[] {
                        XML_APIS_RELOCATED,
                        COMMON_SLF4J_API_DEPENDENCY_TREE,
                        COMMON_SLF4J_JBOSS_LOGMANAGER_DEPENDENCY_TREE,
                        WARNING_SYS_MODULE_PATH
                };
        }
        return new Pattern[] {};
    }

    enum OS {
        MAC, LINUX, WINDOWS, UNKNOWN;
        public static OS current() {
            if (isMac()) {
                return MAC;
            } else if (isWindows()) {
                return WINDOWS;
            } else if (isLinux()) {
                return LINUX;
            } else {
                return UNKNOWN;
            }
        }
    }
    private static boolean isMac() {
        return System.getProperty("os.name").toLowerCase().contains("mac");
    }
    private static boolean isWindows() {
        return System.getProperty("os.name").toLowerCase().contains("windows");
    }
    private static boolean isLinux() {
        return System.getProperty("os.name").toLowerCase().contains("linux");
    }
}
