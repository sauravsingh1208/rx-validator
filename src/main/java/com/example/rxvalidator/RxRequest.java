package com.example;

import com.example.rxvalidator.EyeInput;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class RxRequest {

    @NotNull(message = "Right eye (OD) data is required")
    @Valid
    private EyeInput rightEye;

    @NotNull(message = "Left eye (OS) data is required")
    @Valid
    private EyeInput leftEye;

    public EyeInput getRightEye() { return rightEye; }
    public void setRightEye(EyeInput rightEye) { this.rightEye = rightEye; }

    public EyeInput getLeftEye() { return leftEye; }
    public void setLeftEye(EyeInput leftEye) { this.leftEye = leftEye; }
}