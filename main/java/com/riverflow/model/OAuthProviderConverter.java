package com.riverflow.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class OAuthProviderConverter implements AttributeConverter<User.OAuthProvider, String> {
    @Override
    public String convertToDatabaseColumn(User.OAuthProvider attribute) {
        return attribute == null ? null : attribute.name().toLowerCase();
    }

    @Override
    public User.OAuthProvider convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        try {
            return User.OAuthProvider.valueOf(dbData.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid OAuth provider value: " + dbData);
        }
    }
}
