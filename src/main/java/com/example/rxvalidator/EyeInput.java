package com.example.rxvalidator;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class EyeInput {

    @NotNull(message = "SPH (Sphere) is required")
    @DecimalMin(value = "-20.00", message = "SPH cannot be lower than -20.00 D")
    @DecimalMax(value = "20.00", message = "SPH cannot exceed +20.00 D")
    private BigDecimal sph;

    @DecimalMin(value = "-10.00", message = "CYL cannot be lower than -10.00 D")
    @DecimalMax(value = "10.00", message = "CYL cannot exceed +10.00 D")
    private BigDecimal cyl;

    @Min(value = 1, message = "Axis must be between 1 and 180 degrees")
    @Max(value = 180, message = "Axis must be between 1 and 180 degrees")
    private Integer axis;

    @AssertTrue(message = "SPH must be a multiple of 0.25 (e.g., -1.25, +0.50)")
    public boolean isSphStepValid() {
        return sph == null || sph.remainder(new BigDecimal("0.25")).compareTo(BigDecimal.ZERO) == 0;
    }

    @AssertTrue(message = "CYL must be a multiple of 0.25 (e.g., -0.75, +1.00)")
    public boolean isCylStepValid() {
        return cyl == null || cyl.remainder(new BigDecimal("0.25")).compareTo(BigDecimal.ZERO) == 0;
    }

    @AssertTrue(message = "Axis is required when CYL is non-zero, and must be blank when CYL is 0 or empty")
    public boolean isCylAxisConsistent() {
        boolean hasCyl = cyl != null && cyl.compareTo(BigDecimal.ZERO) != 0;
        return hasCyl ? (axis != null) : (axis == null);
    }

    public BigDecimal getSph() { return sph; }
    public void setSph(BigDecimal sph) { this.sph = sph; }

    public BigDecimal getCyl() { return cyl; }
    public void setCyl(BigDecimal cyl) { this.cyl = cyl; }

    public Integer getAxis() { return axis; }
    public void setAxis(Integer axis) { this.axis = axis; }
}