package v;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o extends u {

    /* renamed from: a, reason: collision with root package name */
    public final long f3274a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3275b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3276c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f3277d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f3278e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public final h1 f3279f = new h1(d0.j.f1031g, u0.f3366g);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f3280g;

    public o(q qVar, long j4, boolean z4, boolean z5, a1.d dVar) {
        this.f3280g = qVar;
        this.f3274a = j4;
        this.f3275b = z4;
        this.f3276c = z5;
    }

    @Override // v.u
    public final void a(x xVar, o3.e eVar) {
        this.f3280g.f3298b.a(xVar, eVar);
    }

    @Override // v.u
    public final void b() {
        q qVar = this.f3280g;
        qVar.A--;
    }

    @Override // v.u
    public final boolean c() {
        return this.f3280g.f3298b.c();
    }

    @Override // v.u
    public final boolean d() {
        return this.f3275b;
    }

    @Override // v.u
    public final boolean e() {
        return this.f3276c;
    }

    @Override // v.u
    public final long f() {
        return this.f3274a;
    }

    @Override // v.u
    public final t g() {
        return this.f3280g.f3304h;
    }

    @Override // v.u
    public final m1 h() {
        return (m1) this.f3279f.getValue();
    }

    @Override // v.u
    public final h3.i i() {
        return this.f3280g.f3298b.i();
    }

    @Override // v.u
    public final void j(x xVar) {
        q qVar = this.f3280g;
        qVar.f3298b.j(qVar.f3304h);
        qVar.f3298b.j(xVar);
    }

    @Override // v.u
    public final w0 k(x0 x0Var) {
        return this.f3280g.f3298b.k(x0Var);
    }

    @Override // v.u
    public final void l(Set set) {
        HashSet hashSet = this.f3277d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f3277d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // v.u
    public final void m(q qVar) {
        this.f3278e.add(qVar);
    }

    @Override // v.u
    public final void n(x xVar) {
        this.f3280g.f3298b.n(xVar);
    }

    @Override // v.u
    public final void o() {
        this.f3280g.A++;
    }

    @Override // v.u
    public final void p(q qVar) {
        HashSet hashSet = this.f3277d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                p3.g.c(qVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(qVar.f3299c);
            }
        }
        LinkedHashSet linkedHashSet = this.f3278e;
        if (!(linkedHashSet instanceof q3.a) || (linkedHashSet instanceof q3.b)) {
            linkedHashSet.remove(qVar);
        } else {
            p3.q.e(linkedHashSet, "kotlin.collections.MutableCollection");
            throw null;
        }
    }

    @Override // v.u
    public final void q(x xVar) {
        this.f3280g.f3298b.q(xVar);
    }

    public final void r() {
        LinkedHashSet<q> linkedHashSet = this.f3278e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f3277d;
        if (hashSet != null) {
            for (q qVar : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(qVar.f3299c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
