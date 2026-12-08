// Plugin versions for every project. Each project applies the plugins it needs.
plugins {
	kotlin("jvm") version "2.4.21" apply false
	kotlin("plugin.allopen") version "2.4.21" apply false
	kotlin("plugin.spring") version "2.4.21" apply false
	kotlin("plugin.jpa") version "2.4.21" apply false
	kotlin("kapt") version "2.4.21" apply false
	id("org.springframework.boot") version "4.2.0" apply false
	id("io.spring.dependency-management") version "1.1.7" apply false
	id("org.openapi.generator") version "7.28.0" apply false
}

subprojects {
	group = "art.liminis"
	version = "0.0.1-SNAPSHOT"
	// Past the version Spring Boot 4.2.0 manages, for known vulnerabilities fixed since: Tomcat 11.0.27 has critical
	// ones (CVE-2026-116561, CVE-2026-118028). Remove once Spring Boot manages that version or a newer one.
	extra["tomcat.version"] = "11.0.29"
}
