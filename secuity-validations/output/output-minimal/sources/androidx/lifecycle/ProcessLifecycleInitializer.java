package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.w;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements d3.a {
    @Override // d3.a
    public List a() {
        return j3.q.k();
    }

    @Override // d3.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public o b(Context context) {
        v3.n.e(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        v3.n.d(aVarE, "getInstance(...)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        l.a(context);
        w.b bVar = w.f1161u;
        bVar.b(context);
        return bVar.a();
    }
}
