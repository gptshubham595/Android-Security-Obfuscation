package t2;

import b1.m;
import java.util.Iterator;
import java.util.LinkedHashSet;
import z3.b0;
import z3.p;
import z3.s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public int f2895e;

    /* renamed from: f, reason: collision with root package name */
    public d f2896f;

    /* renamed from: a, reason: collision with root package name */
    public final b0 f2891a = s.a(f.f2900a);

    /* renamed from: b, reason: collision with root package name */
    public final p f2892b = new p(s.a(new c()));

    /* renamed from: c, reason: collision with root package name */
    public final e3.k f2893c = new e3.k();

    /* renamed from: d, reason: collision with root package name */
    public final e3.k f2894d = new e3.k();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f2897g = new LinkedHashSet();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f2898h = new LinkedHashSet();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f2899i = new LinkedHashSet();

    public final void a(m mVar, d dVar, int i4) {
        if (dVar.f2889a == null) {
            (i4 != 0 ? i4 != 1 ? this.f2897g : this.f2898h : this.f2899i).add(dVar);
            dVar.f2889a = mVar;
            p3.g.e((c) this.f2892b.f4042d.getValue(), "history");
            dVar.b();
            return;
        }
        throw new IllegalArgumentException(("Input '" + dVar + "' is already added to dispatcher " + dVar.f2889a + '.').toString());
    }

    public final void b() {
        Iterator it = this.f2893c.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        Iterator it2 = this.f2894d.iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            throw new ClassCastException();
        }
    }
}
