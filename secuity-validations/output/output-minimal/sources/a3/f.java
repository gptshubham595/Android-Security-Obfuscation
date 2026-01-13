package a3;

import a3.b;
import android.os.Bundle;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final c3.b f48a;

    /* renamed from: b, reason: collision with root package name */
    private b.C0000b f49b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface a {
        void a(i iVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface b {
        Bundle a();
    }

    public f(c3.b bVar) {
        n.e(bVar, "impl");
        this.f48a = bVar;
    }

    public final Bundle a(String str) {
        n.e(str, "key");
        return this.f48a.c(str);
    }

    public final b b(String str) {
        n.e(str, "key");
        return this.f48a.d(str);
    }

    public final void c(String str, b bVar) {
        n.e(str, "key");
        n.e(bVar, "provider");
        this.f48a.j(str, bVar);
    }

    public final void d(Class cls) throws NoSuchMethodException, SecurityException {
        n.e(cls, "clazz");
        if (!this.f48a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        b.C0000b c0000b = this.f49b;
        if (c0000b == null) {
            c0000b = new b.C0000b(this);
        }
        this.f49b = c0000b;
        try {
            cls.getDeclaredConstructor(null);
            b.C0000b c0000b2 = this.f49b;
            if (c0000b2 != null) {
                String name = cls.getName();
                n.d(name, "getName(...)");
                c0000b2.b(name);
            }
        } catch (NoSuchMethodException e5) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
        }
    }

    public final void e(String str) {
        n.e(str, "key");
        this.f48a.k(str);
    }
}
