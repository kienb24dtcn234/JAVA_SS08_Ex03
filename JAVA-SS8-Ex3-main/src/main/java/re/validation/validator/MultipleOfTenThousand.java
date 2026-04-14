package re.validation.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

// 1) Input: withdrawAmount (Long/Integer) từ form/API, output: hợp lệ hoặc không hợp lệ.
// 2) Cần Custom Annotation vì @Min chỉ check ≥ 50.000, không kiểm tra được “bội số của 10.000” → tách ra @MultipleOfTenThousand để Controller sạch.
// 3) Logic validator: nếu null (kết hợp thêm @NotNull ở DTO nếu cần), < 50_000 hoặc không chia hết cho 10_000 thì invalid, còn lại valid.
// 4) Bẫy dữ liệu: luôn xử lý an toàn với null và số âm (vd: -50_000), chỉ trả về false, không ném Exception.

@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTenThousand {

    String message() default "Số tiền phải ≥ 50.000 và là bội số của 10.000";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
