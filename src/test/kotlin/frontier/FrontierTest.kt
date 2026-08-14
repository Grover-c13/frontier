package frontier

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class FrontierTest : StringSpec({
    "greeting returns the project name" {
        greeting() shouldBe "frontier-mc"
    }
})
