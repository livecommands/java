package io.github.livecommands.core;

/**
 * LiveCommands Framework - Core API
 *
 * <p>Build CLI tools you'll love to maintain. A Java framework born from
 * the need for clean, hierarchical, and self-documenting code that
 * accelerates development instead of slowing it down.</p>
 *
 * <p>The LiveCommands Framework brings commands to life through runtime discovery,
 * intelligent help generation, and fluent interfaces that make CLI tools
 * a joy to use and maintain.</p>
 *
 * <h2>Key Principles:</h2>
 * <ul>
 *   <li><b>Zero Boilerplate</b> - Code is documentation</li>
 *   <li><b>Runtime Discovery</b> - Explore without manuals</li>
 *   <li><b>Intelligent Errors</b> - Errors that teach</li>
 *   <li><b>Clean Architecture</b> - Code you'll love to maintain</li>
 * </ul>
 *
 * @see <a href="https://github.com/livecommands/spec">LiveCommands Specification</a>
 */
public class LiveCommands {

    /**
     * Welcome to LiveCommands Framework for Java.
     *
     * <p>This is a placeholder package that reserves the namespace for the
     * upcoming LiveCommands Java implementation.</p>
     *
     * <p>The actual implementation is currently in development and will be
     * available soon. Follow our progress on GitHub.</p>
     */
    public static final String VERSION = "0.1.0";
    public static final String SPECIFICATION_URL = "https://github.com/livecommands/spec";

    /**
     * Returns the framework version and philosophy.
     *
     * @return Welcome message with version information
     */
    public static String welcome() {
        return String.format(
            "LiveCommands Framework v%s - Building CLI tools you'll love to maintain%n" +
            "Specification: %s",
            VERSION, SPECIFICATION_URL
        );
    }
}
