package bitxon.quarkus.customization;

import bitxon.common.api.model.error.ErrorResponse;
import io.quarkus.runtime.annotations.RegisterForReflection;

/**
 * Native image: exception handlers return untyped {@code Response}, so Quarkus can't detect its entity type.
 */
@RegisterForReflection(targets = ErrorResponse.class)
public class ReflectionConfig {
}
