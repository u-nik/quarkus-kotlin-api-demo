package org.acme

import io.quarkus.hibernate.orm.panache.PanacheEntity
import jakarta.persistence.Entity


/**
 * Example JPA entity defined as a Panache Entity.
 * An ID field of Long type is provided, if you want to define your own ID field extends `PanacheEntityBase` instead.
 *
 * This uses the active record pattern, you can also use the repository pattern instead:
 * .
 *
 * Usage (more example on the documentation)
 *
 * ```
 *     fun doSomething() {
 *         val entity1 = MyEntity()
 *         entity1.field = "field-1"
 *         entity1.persist()
 *
 *         val entities = MyEntity.listAll()
 *     }
 * ```
 */
@Entity
class MyEntity : PanacheEntity() {
    var field: String? = null
}

