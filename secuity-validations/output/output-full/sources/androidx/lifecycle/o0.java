package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import b1.d1;
import com.example.sample.MainActivity;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o0 implements s0 {

    /* renamed from: d, reason: collision with root package name */
    public final Application f211d;

    /* renamed from: e, reason: collision with root package name */
    public final r0 f212e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f213f;

    /* renamed from: g, reason: collision with root package name */
    public final w f214g;

    /* renamed from: h, reason: collision with root package name */
    public final d1 f215h;

    public o0(Application application, MainActivity mainActivity, Bundle bundle) {
        r0 r0Var;
        this.f215h = (d1) mainActivity.f269g.f335f;
        this.f214g = mainActivity.f38d;
        this.f213f = bundle;
        this.f211d = application;
        if (application != null) {
            if (r0.f226h == null) {
                r0.f226h = new r0(application);
            }
            r0Var = r0.f226h;
            p3.g.b(r0Var);
        } else {
            r0Var = new r0(null);
        }
        this.f212e = r0Var;
    }

    @Override // androidx.lifecycle.s0
    public final q0 a(Class cls) throws NoSuchMethodException, SecurityException {
        AutoCloseable autoCloseable;
        Application application;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        w wVar = this.f214g;
        if (wVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.f211d == null) ? p0.a(cls, p0.f223b) : p0.a(cls, p0.f222a);
        if (constructorA == null) {
            if (this.f211d != null) {
                return this.f212e.a(cls);
            }
            if (a2.b.f39e == null) {
                a2.b.f39e = new a2.b(6);
            }
            p3.g.b(a2.b.f39e);
            return o1.b.h(cls);
        }
        d1 d1Var = this.f215h;
        p3.g.b(d1Var);
        h0 h0VarB = k0.b(d1Var.h(canonicalName), this.f213f);
        i0 i0Var = new i0(canonicalName, h0VarB);
        i0Var.e(wVar, d1Var);
        p pVar = wVar.f234c;
        if (pVar == p.f217e || pVar.compareTo(p.f219g) >= 0) {
            d1Var.m();
        } else {
            wVar.a(new h(wVar, d1Var));
        }
        q0 q0VarB = (!zIsAssignableFrom || (application = this.f211d) == null) ? p0.b(cls, constructorA, h0VarB) : p0.b(cls, constructorA, application, h0VarB);
        q0VarB.getClass();
        s2.a aVar = q0VarB.f224a;
        if (aVar == null) {
            return q0VarB;
        }
        if (aVar.f2870d) {
            s2.a.a(i0Var);
            return q0VarB;
        }
        synchronized (aVar.f2867a) {
            autoCloseable = (AutoCloseable) aVar.f2868b.put("androidx.lifecycle.savedstate.vm.tag", i0Var);
        }
        s2.a.a(autoCloseable);
        return q0VarB;
    }
}
