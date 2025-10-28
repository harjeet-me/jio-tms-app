package com.jio.tmsapp.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.cache.JCacheManagerCustomizer;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.info.GitProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.*;
import tech.jhipster.config.JHipsterProperties;
import tech.jhipster.config.cache.PrefixedKeyGenerator;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private GitProperties gitProperties;
    private BuildProperties buildProperties;
    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        JHipsterProperties.Cache.Ehcache ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration = Eh107Configuration.fromEhcacheCacheConfiguration(
            CacheConfigurationBuilder.newCacheConfigurationBuilder(
                Object.class,
                Object.class,
                ResourcePoolsBuilder.heap(ehcache.getMaxEntries())
            )
                .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                .build()
        );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, com.jio.tmsapp.repository.UserRepository.USERS_BY_LOGIN_CACHE);
            createCache(cm, com.jio.tmsapp.repository.UserRepository.USERS_BY_EMAIL_CACHE);
            createCache(cm, com.jio.tmsapp.domain.User.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Authority.class.getName());
            createCache(cm, com.jio.tmsapp.domain.User.class.getName() + ".authorities");
            createCache(cm, com.jio.tmsapp.domain.FileEnvelope.class.getName());
            createCache(cm, com.jio.tmsapp.domain.FileEnvelope.class.getName() + ".fileSystems");
            createCache(cm, com.jio.tmsapp.domain.FileEnvelope.class.getName() + ".fileEnvelopes");
            createCache(cm, com.jio.tmsapp.domain.FileSystem.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Email.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Conversation.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Conversation.class.getName() + ".emails");
            createCache(cm, com.jio.tmsapp.domain.Message.class.getName());
            createCache(cm, com.jio.tmsapp.domain.DynamicData.class.getName());
            createCache(cm, com.jio.tmsapp.domain.DynamicData.class.getName() + ".dynamicObjects");
            createCache(cm, com.jio.tmsapp.domain.DynamicObject.class.getName());
            createCache(cm, com.jio.tmsapp.domain.AuditInfo.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Discrim.class.getName());
            createCache(cm, com.jio.tmsapp.domain.AddressList.class.getName());
            createCache(cm, com.jio.tmsapp.domain.AddressList.class.getName() + ".addresses");
            createCache(cm, com.jio.tmsapp.domain.CompanyProfile.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Customer.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Customer.class.getName() + ".loadOrders");
            createCache(cm, com.jio.tmsapp.domain.Customer.class.getName() + ".invoices");
            createCache(cm, com.jio.tmsapp.domain.Customer.class.getName() + ".payments");
            createCache(cm, com.jio.tmsapp.domain.Customer.class.getName() + ".charges");
            createCache(cm, com.jio.tmsapp.domain.Commodity.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Trip.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Trip.class.getName() + ".invoices");
            createCache(cm, com.jio.tmsapp.domain.Trip.class.getName() + ".shippers");
            createCache(cm, com.jio.tmsapp.domain.Trip.class.getName() + ".consignees");
            createCache(cm, com.jio.tmsapp.domain.Trip.class.getName() + ".tripStops");
            createCache(cm, com.jio.tmsapp.domain.Invoice.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Invoice.class.getName() + ".invoiceItems");
            createCache(cm, com.jio.tmsapp.domain.Invoice.class.getName() + ".invoiceHistories");
            createCache(cm, com.jio.tmsapp.domain.Invoice.class.getName() + ".invoiceReports");
            createCache(cm, com.jio.tmsapp.domain.PaymentList.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Payment.class.getName());
            createCache(cm, com.jio.tmsapp.domain.InvoiceReport.class.getName());
            createCache(cm, com.jio.tmsapp.domain.InvoiceReport.class.getName() + ".invoices");
            createCache(cm, com.jio.tmsapp.domain.InvoiceItem.class.getName());
            createCache(cm, com.jio.tmsapp.domain.ProductItem.class.getName());
            createCache(cm, com.jio.tmsapp.domain.ProductItem.class.getName() + ".customers");
            createCache(cm, com.jio.tmsapp.domain.AccountingProfile.class.getName());
            createCache(cm, com.jio.tmsapp.domain.AccountingProfile.class.getName() + ".transactions");
            createCache(cm, com.jio.tmsapp.domain.Transaction.class.getName());
            createCache(cm, com.jio.tmsapp.domain.TripStopList.class.getName());
            createCache(cm, com.jio.tmsapp.domain.TripStop.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Equipment.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Equipment.class.getName() + ".trips");
            createCache(cm, com.jio.tmsapp.domain.Insurance.class.getName());
            createCache(cm, com.jio.tmsapp.domain.ContactList.class.getName());
            createCache(cm, com.jio.tmsapp.domain.ContactList.class.getName() + ".contacts");
            createCache(cm, com.jio.tmsapp.domain.Contact.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Driver.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Driver.class.getName() + ".tripStops");
            createCache(cm, com.jio.tmsapp.domain.Carrier.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Carrier.class.getName() + ".loadOrders");
            createCache(cm, com.jio.tmsapp.domain.Location.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Location.class.getName() + ".trippicks");
            createCache(cm, com.jio.tmsapp.domain.Location.class.getName() + ".tripdrops");
            createCache(cm, com.jio.tmsapp.domain.Shipper.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Consignee.class.getName());
            createCache(cm, com.jio.tmsapp.domain.InvoiceHistory.class.getName());
            createCache(cm, com.jio.tmsapp.domain.AccountHistory.class.getName());
            createCache(cm, com.jio.tmsapp.domain.Report.class.getName());
            // jhipster-needle-ehcache-add-entry
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }

    @Autowired(required = false)
    public void setGitProperties(GitProperties gitProperties) {
        this.gitProperties = gitProperties;
    }

    @Autowired(required = false)
    public void setBuildProperties(BuildProperties buildProperties) {
        this.buildProperties = buildProperties;
    }

    @Bean
    public KeyGenerator keyGenerator() {
        return new PrefixedKeyGenerator(this.gitProperties, this.buildProperties);
    }
}
