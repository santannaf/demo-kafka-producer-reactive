package santannaf.demo.producer.reactive.demoappproducerreactive

import com.github.avrokotlin.avro4k.Avro
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.SendResult
import org.springframework.stereotype.Component
import reactor.core.publisher.Mono
import reactor.core.scheduler.Schedulers

@Component
class TodoProducer(
    private val kafkaTemplate: KafkaTemplate<String, Any>,
    private val avro: Avro
) : TodoAny {
    private val logger = LoggerFactory.getLogger(javaClass)

    override fun publish(message: Todo): Mono<SendResult<String, Any>> {

        logger.info("Send message (reactive env) from kafka topic !")

        return Mono.fromCallable {
            avro.toRecord(Todo.serializer(), message)
        }
            .subscribeOn(Schedulers.boundedElastic())
            .flatMap { bytes ->
                Mono.fromFuture {
                    kafkaTemplate.send("topic-v2", bytes)
                }
            }
            .doOnSuccess { result ->
                if (result != null) {
                    logger.info(
                        "Mensagem enviada com sucesso para o tópico={} partition={} offset={} key={} timestamp={}",
                        result.recordMetadata.topic(),
                        result.recordMetadata.partition(),
                        result.recordMetadata.offset(),
                        result.producerRecord.key(),
                        result.recordMetadata.timestamp()
                    )
                }
            }
            .doOnError { ex ->
                logger.error("Falha ao enviar mensagem para topic-v2", ex)
            }
    }
}
