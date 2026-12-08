package defi.ticketsupport.setting.Config;


import defi.ticketsupport.setting.custom_annotation.LogExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class AspectOrientation {

    private static final Logger log = LoggerFactory.getLogger(AspectOrientation.class);

    @Around("@annotation(logExecutionTime)")
    public Object timeComputer(ProceedingJoinPoint joinPoint, LogExecutionTime logExecutionTime) throws Throwable {

        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long durationMs = System.currentTimeMillis() - start;

            String name = logExecutionTime.value().isBlank()
                    ? joinPoint.getSignature().toShortString()
                    : logExecutionTime.value();

            log.info("{} took {} ms", name, durationMs);
        }
    }
}