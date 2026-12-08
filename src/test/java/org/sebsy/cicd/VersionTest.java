package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Arrange / Act / Assert, one behaviour per test — the shape the labs extend. */
class VersionTest {

    @Test
    @DisplayName("parse reads MAJOR.MINOR.PATCH")
    void parse_reads_the_three_numbers() {
        Version version = Version.parse("1.4.2");

        assertEquals(1, version.major());
        assertEquals(4, version.minor());
        assertEquals(2, version.patch());
    }

    @Test
    @DisplayName("parse accepts 0.0.0, the lowest version")
    void parse_accepts_the_lowest_version() {
        Version version = Version.parse("0.0.0");

        assertEquals(new Version(0, 0, 0), version);
    }

    @Test
    @DisplayName("a new patch update the verion")
    void next_patch_update_version() {
        Version next = Version.parse("1.4.2").nextVersion("patch");

        assertEquals("1.4.3", next.toString());
    }

    @Test
    @DisplayName("a feature resets the patch")
    void next_minor_resets_the_patch() {
        Version next = Version.parse("1.4.2").nextVersion("minor");

        assertEquals("1.5.0", next.toString());
    }

    @Test
    @DisplayName("a major resets the minor")
    void next_major_resets_the_minor() {
        Version next = Version.parse("1.4.2").nextVersion("major");

        assertEquals("2.0.0", next.toString());
    }

    @Test
    @DisplayName("versions compare number by number, not as text")
    void compare_is_numeric() {
        assertTrue(Version.parse("1.10.0").compareTo(Version.parse("1.9.0")) > 0);
        assertTrue(Version.parse("2.0.0").compareTo(Version.parse("1.99.99")) > 0);
        assertTrue(Version.parse("1.4.2").compareTo(Version.parse("1.4.2")) == 0);
    }

    @Test
    @DisplayName("a malformed version is rejected, never guessed")
    void parse_rejects_garbage() {
        assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));
        assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4.z"));
        assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4.-2"));
        assertThrows(IllegalArgumentException.class, () -> Version.parse("1.-4.2"));
        assertThrows(IllegalArgumentException.class, () -> Version.parse("-1.4.2"));
        assertThrows(
                IllegalArgumentException.class, () -> Version.parse("1.4.2").nextVersion("azerty"));
    }
}
