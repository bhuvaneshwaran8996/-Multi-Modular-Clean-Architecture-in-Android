sealed class Build {
    open val isMinifyEnabled = false
    open val isDebuggable = false
    open var versionNameSuffix = ""
    open var applicationIdSuffix = ""
    open val enableUnitTestCoverage = false

    object Debug : Build() {
        override val isDebuggable = true
        override val isMinifyEnabled = false
        override val enableUnitTestCoverage = true
        override var versionNameSuffix: String
            get() = "-DEBUG"
            set(value) {}
        override var applicationIdSuffix: String
            get() = ".debug"
            set(value) {}
    }

    object ReleaseExternalQa : Build() {
        override val isDebuggable = false
        override val isMinifyEnabled = false
        override val enableUnitTestCoverage = true
        override var versionNameSuffix: String
            get() = "-QA"
            set(value) {}
        override var applicationIdSuffix: String
            get() = ".releaseExternalQa"
            set(value) {}
    }

    object Release : Build() {
        override val isDebuggable = false
        override val isMinifyEnabled = true
        override val enableUnitTestCoverage = false
    }
}