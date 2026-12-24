package dev.sainarmada.compliance.domain;
import jakarta.validation.constraints.*;
public record OnboardingRequest(
    @NotBlank @Size(max=120) String customerName,
    @NotNull CustomerType customerType,
    @NotBlank @Pattern(regexp="[A-Z]{2}") String countryCode,
    boolean politicallyExposed, boolean adverseMedia, boolean highRiskIndustry) {}
