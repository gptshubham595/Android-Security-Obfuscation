package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.l0;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h0 extends l0.e implements l0.c {

    /* renamed from: b, reason: collision with root package name */
    private Application f1108b;

    /* renamed from: c, reason: collision with root package name */
    private final l0.c f1109c;

    /* renamed from: d, reason: collision with root package name */
    private Bundle f1110d;

    /* renamed from: e, reason: collision with root package name */
    private k f1111e;

    /* renamed from: f, reason: collision with root package name */
    private a3.f f1112f;

    public h0(Application application, a3.i iVar, Bundle bundle) {
        v3.n.e(iVar, "owner");
        this.f1112f = iVar.a();
        this.f1111e = iVar.f();
        this.f1110d = bundle;
        this.f1108b = application;
        this.f1109c = application != null ? l0.a.f1134f.a(application) : new l0.a();
    }

    @Override // androidx.lifecycle.l0.c
    public k0 a(Class cls) {
        v3.n.e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.l0.c
    public k0 b(z3.b bVar, w2.a aVar) {
        v3.n.e(bVar, "modelClass");
        v3.n.e(aVar, "extras");
        return c(t3.a.a(bVar), aVar);
    }

    @Override // androidx.lifecycle.l0.c
    public k0 c(Class cls, w2.a aVar) {
        v3.n.e(cls, "modelClass");
        v3.n.e(aVar, "extras");
        String str = (String) aVar.a(l0.f1132c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (aVar.a(d0.f1096a) == null || aVar.a(d0.f1097b) == null) {
            if (this.f1111e != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) aVar.a(l0.a.f1136h);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? i0.c(cls, i0.f1114b) : i0.c(cls, i0.f1113a);
        return constructorC == null ? this.f1109c.c(cls, aVar) : (!zIsAssignableFrom || application == null) ? i0.d(cls, constructorC, d0.b(aVar)) : i0.d(cls, constructorC, application, d0.b(aVar));
    }

    @Override // androidx.lifecycle.l0.e
    public void d(k0 k0Var) throws NoSuchMethodException, SecurityException {
        v3.n.e(k0Var, "viewModel");
        if (this.f1111e != null) {
            a3.f fVar = this.f1112f;
            v3.n.b(fVar);
            k kVar = this.f1111e;
            v3.n.b(kVar);
            j.a(k0Var, fVar, kVar);
        }
    }

    public final k0 e(String str, Class cls) throws NoSuchMethodException, SecurityException {
        k0 k0VarD;
        Application application;
        v3.n.e(str, "key");
        v3.n.e(cls, "modelClass");
        k kVar = this.f1111e;
        if (kVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || this.f1108b == null) ? i0.c(cls, i0.f1114b) : i0.c(cls, i0.f1113a);
        if (constructorC == null) {
            return this.f1108b != null ? this.f1109c.a(cls) : l0.d.f1140b.a().a(cls);
        }
        a3.f fVar = this.f1112f;
        v3.n.b(fVar);
        c0 c0VarB = j.b(fVar, kVar, str, this.f1110d);
        if (!zIsAssignableFrom || (application = this.f1108b) == null) {
            k0VarD = i0.d(cls, constructorC, c0VarB.b());
        } else {
            v3.n.b(application);
            k0VarD = i0.d(cls, constructorC, application, c0VarB.b());
        }
        k0VarD.a("androidx.lifecycle.savedstate.vm.tag", c0VarB);
        return k0VarD;
    }
}
