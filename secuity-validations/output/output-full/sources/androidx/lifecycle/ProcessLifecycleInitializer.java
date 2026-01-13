package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements y2.b {
    @Override // y2.b
    public final List a() {
        return e3.u.f1130d;
    }

    @Override // y2.b
    public final Object b(Context context) {
        p3.g.e(context, "context");
        y2.a aVarC = y2.a.c(context);
        p3.g.d(aVarC, "getInstance(...)");
        if (!aVarC.f3772b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!r.f225a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            p3.g.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new q());
        }
        c0 c0Var = c0.f175l;
        c0Var.getClass();
        c0Var.f180h = new Handler();
        c0Var.f181i.d(o.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        p3.g.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new b0(c0Var));
        return c0Var;
    }
}
