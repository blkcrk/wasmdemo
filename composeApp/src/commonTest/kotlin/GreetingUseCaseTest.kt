import UseCase.GreetingUseCase
import kotlin.test.Test
import kotlin.test.assertEquals

class GreetingUseCaseTest {
    @Test
    fun greetingIsPersonalized() {
        val useCase = GreetingUseCase()
        val result = useCase("Chris")
        assertEquals("Hello, Chris!", result)
    }

}