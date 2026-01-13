package p3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b implements t3.a, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public transient t3.a f2513d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2514e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f2515f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2516g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2517h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f2518i;

    public b(Object obj, Class cls, String str, String str2, boolean z4) {
        this.f2514e = obj;
        this.f2515f = cls;
        this.f2516g = str;
        this.f2517h = str2;
        this.f2518i = z4;
    }

    public abstract t3.a b();

    public final c e() {
        boolean z4 = this.f2518i;
        Class cls = this.f2515f;
        if (!z4) {
            return o.a(cls);
        }
        o.f2531a.getClass();
        return new j(cls);
    }
}
