package br.sp.senai.escola.config;

import java.util.Locale;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

@Configuration
public class InternacionalizacaoConfig {
	@Bean
	public LocaleResolver localeResolver() {
		AcceptHeaderLocaleResolver
					local = 
					new AcceptHeaderLocaleResolver();
		return local;
	}
}
