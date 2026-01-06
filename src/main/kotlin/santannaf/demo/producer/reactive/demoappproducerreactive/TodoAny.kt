package santannaf.demo.producer.reactive.demoappproducerreactive

import org.springframework.kafka.support.SendResult
import reactor.core.publisher.Mono

interface TodoAny {
    fun publish(message: Todo): Mono<SendResult<String, Any>>
}
