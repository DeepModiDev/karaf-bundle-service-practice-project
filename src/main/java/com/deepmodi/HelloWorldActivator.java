package com.deepmodi;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class HelloWorldActivator implements BundleActivator {

    private ServiceRegistration<HelloWorld> serviceRegistration;

    @Override
    public void start(BundleContext bundleContext) throws Exception {
        System.out.println("Starting Simple Bundle....");

        // Create Service Instance
        HelloWorld world = new HelloWorldImpl();

        // Register service in OSGIs service registery
        serviceRegistration = bundleContext.registerService(
                HelloWorld.class,
                world,
                null
        );

        System.out.println("HelloService registered successfully!");
    }

    @Override
    public void stop(BundleContext bundleContext) throws Exception {
        System.out.println("Stopping Simple Bundle...");

        // Unregister service
        if(serviceRegistration != null){
            serviceRegistration.unregister();
        }

        System.out.println("Simple Bundle stopped.");
    }
}
