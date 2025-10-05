import io.qameta.allure.Allure.step

fun <T> T.assertEquals(fieldName: String, trueArg: T): T {
    step("Проверяем, что значение $fieldName = $trueArg") { step ->
            step.parameter("Expected", trueArg)
            step.parameter("Actual", this)
            assert(this == trueArg)
    }
    return this
}

fun <T> T.assertIsNull(fieldName: String) {
    step("Проверяем, что $fieldName = null") { _ ->
        assert(this == null)
    }
}

fun <T> T.assertIsNotNull(fieldName: String): T {
    step("Проверяем, что $fieldName = null") { _ ->
        assert(this != null)
    }
    return this
}