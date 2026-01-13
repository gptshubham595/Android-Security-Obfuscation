package b0;

import e3.i;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends i implements y.b {

    /* renamed from: g, reason: collision with root package name */
    public static final b f298g;

    /* renamed from: d, reason: collision with root package name */
    public final Object f299d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f300e;

    /* renamed from: f, reason: collision with root package name */
    public final a0.c f301f;

    static {
        c0.b bVar = c0.b.f643a;
        f298g = new b(bVar, bVar, a0.c.f5f);
    }

    public b(Object obj, Object obj2, a0.c cVar) {
        this.f299d = obj;
        this.f300e = obj2;
        this.f301f = cVar;
    }

    @Override // e3.a
    public final int a() {
        a0.c cVar = this.f301f;
        cVar.getClass();
        return cVar.f7e;
    }

    @Override // e3.a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f301f.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.f299d, this.f301f);
    }
}
