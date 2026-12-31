package io.ebean.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a property as holding sensitive data, such as personal or payment details.
 * <p>
 * Ebean masks the values of a sensitive property in the SQL bind log and in the bind values of
 * a slow query event. Text of up to three characters is logged as asterisks only, one for each
 * character. Longer text shows its first and last character with one asterisk for each
 * character in between, so {@code 123-45-6789} is logged as {@code 1*********9}. Text of four
 * characters therefore shows two of them, as in {@code 1**4}, so this mask does not suit a short
 * secret such as a PIN. Any other value, such as a number, a date, a Boolean, an enum or a JSON
 * document, is logged as {@code ****}. Insert and update statements log
 * {@code <property>=<masked value>}, and query expressions that compare a value with the
 * property log the masked value. A search such as {@code startsWith} logs the masked value with
 * its wildcards, and a raw {@code like} pattern is logged as {@code ****}, because its wildcards
 * cannot be told apart from the value.
 * <p>
 * The value itself is bound and stored unchanged, so use {@link Encrypted} as well when it must
 * also be encrypted.
 * <p>
 * It applies to a scalar property of any type, including {@link DbJson} and {@link DbArray}
 * properties. On an {@code @Embedded} property it applies to every scalar property of the
 * embedded bean, and in an embeddable class it applies to that property wherever the class is
 * embedded. It has no effect on an association or element collection property, and it is not
 * intended for an id property, whose value Ebean also logs and caches elsewhere.
 * <p>
 * Values that do not pass through a property binding are logged as given: bind values of raw
 * SQL, such as {@code SqlQuery}, {@code SqlUpdate} and raw expressions, the named parameters of
 * an {@code Update} statement, and the rows of an element collection, including those of an
 * embeddable element. Other outputs, such as change logs and captured query plans, contain the
 * values as well.
 *
 * <h3>Example:</h3>
 * <pre>{@code
 *
 * @Sensitive
 * String taxNumber;
 *
 * @Sensitive
 * LocalDate dateOfBirth;
 *
 * }</pre>
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Sensitive {

}
