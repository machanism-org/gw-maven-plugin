/* @guidance: >>> ${guidances}/package-info-javadoc.md */
/**
 * Provides the Maven-plugin integration layer for Machai Ghostwriter.
 *
 * <p>This package adapts Maven goal execution to Ghostwriter's guidance and act
 * processors. Its mojos bind Maven parameters and execution context, resolve
 * provider configuration and credentials, select project paths, and supply
 * Maven project metadata to the processor layer. Maven lifecycle integration
 * stays in this package; file traversal and workflow execution are delegated to
 * Ghostwriter's processor packages.</p>
 *
 * <h2>Shared configuration and tools</h2>
 * <p>{@link AbstractGWMojo} is the base for all goals in this package. It
 * provides the shared scan inputs, Maven project and session context, settings
 * server lookup, configuration loading, exclusion handling, and document-scan
 * support. It loads the configured properties file, when available, then merges
 * credentials and custom XML children from the selected Maven
 * {@code settings.xml} server, and finally applies entries supplied through
 * {@code params}. Values from later sources override earlier values. If Maven
 * project context is available, the goals also register
 * {@code ClassFunctionalTools}, which makes project class metadata available to
 * the processor.</p>
 *
 * <p>{@link AbstractActMojo} extends this shared base for explicit acts. It
 * resolves an inline prompt or reusable act name, supports interactive
 * multi-line input, applies an optional acts-definition location, and delegates
 * execution to {@code ActProcessor}. Its reactor-aware subclass,
 * {@link AbstractActPerModuleMojo}, limits execution to the current module.</p>
 *
 * <h2>Goals and execution models</h2>
 * <dl>
 * <dt>{@link GWMojo} ({@code gw:gw}) and {@link ActMojo} ({@code gw:act})</dt>
 * <dd>Thread-safe aggregator goals that can run without a {@code pom.xml} and
 * coordinate recursive project traversal through Ghostwriter. Child modules
 * are processed before their parents. During parallel Maven execution,
 * Ghostwriter coordinates its configured workers rather than having Maven
 * schedule a separate execution for each module.</dd>
 * <dt>{@link GWPerModuleMojo} ({@code gw:gw-per-module}) and
 * {@link ActPerModuleMojo} ({@code gw:act-per-module})</dt>
 * <dd>Thread-safe, non-aggregator goals that require a Maven project. Maven
 * invokes these goals for eligible reactor modules according to its dependency
 * order. Each invocation processes the current module without recursively
 * processing child modules.</dd>
 * </dl>
 *
 * <h2>Parameters</h2>
 * <p>The guidance and act goals inherit common inputs from
 * {@link AbstractGWMojo}. The configurable workflow properties are
 * {@code gw.model} (provider/model identifier), {@code gw.path} (scan path),
 * {@code gw.instructions} (additional instructions), {@code gw.excludes}
 * (excluded paths or patterns), {@code genai.serverId} (Maven settings server
 * identifier), {@code gw.config} (optional properties file), and
 * {@code params} (additional configuration entries). Maven context inputs
 * include {@code basedir}, {@code project}, {@code session}, and
 * {@code settings}; these are normally supplied by Maven. The act goals also
 * accept {@code gw.act} for prompt text or a reusable act name and
 * {@code gw.acts} for the optional act-definition location.
 *
 * <p>A configured server identifier selects a matching Maven
 * {@code settings.xml} server. Its non-blank username and password, along with
 * custom XML child values, are merged into the workflow configuration. If no
 * server is selected, the configured properties file is used, or the default
 * Ghostwriter configuration is attempted. Explicit {@code params} entries are
 * applied after those sources. The scan path defaults to the execution root
 * for the aggregator guidance goal and to the current module base directory for
 * the per-module guidance goal; act goals use their configured module base
 * directory when no path override is supplied.</p>
 *
 * <h2>Usage examples</h2>
 * <pre>{@code
 * // Scan guidance-bearing files in the main source tree.
 * mvn gw:gw -Dgw.path=src/main/java -Dgw.instructions=docs/guidance.md
 *
 * // Run an inline act or select a reusable act definition.
 * mvn gw:act -Dgw.act="Add missing public API Javadocs"
 * mvn -T 4 gw:act -Dgw.acts=acts -Dgw.act=review
 *
 * // Let Maven invoke a goal for each selected reactor module.
 * mvn gw:gw-per-module -Dgw.path=src/main/java
 * mvn gw:act-per-module -Dgw.act=review
 *
 * // Resolve provider credentials from settings.xml.
 * mvn gw:gw -Dgenai.serverId=my-ai-provider
 * }</pre>
 *
 * @see AbstractGWMojo
 * @see AbstractActMojo
 * @see GWMojo
 * @see GWPerModuleMojo
 * @see ActMojo
 * @see ActPerModuleMojo
 */
package org.machanism.machai.gw.maven;
