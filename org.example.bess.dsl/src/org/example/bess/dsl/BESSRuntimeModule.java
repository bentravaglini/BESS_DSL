
package org.example.bess.dsl;

import org.eclipse.xtext.naming.IQualifiedNameProvider;

public class BESSRuntimeModule extends AbstractBESSRuntimeModule {

    @Override
    public Class<? extends IQualifiedNameProvider>
            bindIQualifiedNameProvider() {
        return BESSQualifiedNameProvider.class;
    }
}
