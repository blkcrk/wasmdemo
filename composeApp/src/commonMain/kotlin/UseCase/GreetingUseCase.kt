package UseCase

class GreetingUseCase {
    operator fun invoke(name: String) = "Hello, $name!"
}