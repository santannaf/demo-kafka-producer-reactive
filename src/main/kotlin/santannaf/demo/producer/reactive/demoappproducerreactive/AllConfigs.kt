package santannaf.demo.producer.reactive.demoappproducerreactive

import com.github.avrokotlin.avro4k.Avro
import com.github.avrokotlin.avro4k.serializer.BigDecimalSerializer
import com.github.avrokotlin.avro4k.serializer.BigIntegerSerializer
import com.github.avrokotlin.avro4k.serializer.LocalDateSerializer
import com.github.avrokotlin.avro4k.serializer.LocalDateTimeSerializer
import com.github.avrokotlin.avro4k.serializer.LocalTimeSerializer
import com.github.avrokotlin.avro4k.serializer.UUIDSerializer
import io.micrometer.context.ContextExecutorService
import io.micrometer.context.ContextRegistry
import io.micrometer.context.ContextSnapshotFactory
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.contextual
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AllConfigs {
    @Bean
    fun avro(): Avro {
        return Avro(
            serializersModule = SerializersModule {
                contextual(UUIDSerializer())
                contextual(BigDecimalSerializer())
                contextual(BigIntegerSerializer())
                contextual(LocalDateTimeSerializer())
                contextual(LocalDateSerializer())
                contextual(LocalTimeSerializer())
            }
        )
    }

    @Bean
    fun executorService(): ExecutorService {
        val delegate = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("vt-", 0).factory())
        return ContextExecutorService.wrap(
            delegate,
            ContextSnapshotFactory.builder().contextRegistry(ContextRegistry.getInstance()).build()
        )
    }
}