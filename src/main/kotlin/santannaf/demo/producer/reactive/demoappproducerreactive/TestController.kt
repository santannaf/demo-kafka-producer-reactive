package santannaf.demo.producer.reactive.demoappproducerreactive

import java.util.*
import java.util.concurrent.ExecutorService
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import kotlin.random.Random

@RestController
@RequestMapping("/todos")
class TestController(
    private val todoAny: TodoAny,
    private val executorService: ExecutorService
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @PostMapping
    fun publisherTodo() {
        logger.info("receive request POST create todo()")

        executorService.submit {
            todoAny.publish(
                Todo(
                    id = Random.nextLong(1, 10001),
                    code = UUID.randomUUID().toString()
                )
            ).subscribe()
        }

        return
    }
}