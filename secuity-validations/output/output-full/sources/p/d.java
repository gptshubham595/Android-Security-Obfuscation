package p;

import l1.g0;
import l1.p;
import w1.i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public String f2461a;

    /* renamed from: b, reason: collision with root package name */
    public g0 f2462b;

    /* renamed from: c, reason: collision with root package name */
    public o1.e f2463c;

    /* renamed from: d, reason: collision with root package name */
    public int f2464d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2465e;

    /* renamed from: f, reason: collision with root package name */
    public int f2466f;

    /* renamed from: g, reason: collision with root package name */
    public int f2467g;

    /* renamed from: i, reason: collision with root package name */
    public w1.c f2469i;

    /* renamed from: j, reason: collision with root package name */
    public l1.a f2470j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2471k;

    /* renamed from: m, reason: collision with root package name */
    public b f2473m;

    /* renamed from: n, reason: collision with root package name */
    public p f2474n;

    /* renamed from: o, reason: collision with root package name */
    public i f2475o;

    /* renamed from: h, reason: collision with root package name */
    public long f2468h = a.f2449a;

    /* renamed from: l, reason: collision with root package name */
    public long f2472l = o1.b.b(0, 0);

    /* renamed from: p, reason: collision with root package name */
    public long f2476p = w1.b.e(0, 0, 0, 0);

    public d(String str, g0 g0Var, o1.e eVar, int i4, boolean z4, int i5, int i6) {
        this.f2461a = str;
        this.f2462b = g0Var;
        this.f2463c = eVar;
        this.f2464d = i4;
        this.f2465e = z4;
        this.f2466f = i5;
        this.f2467g = i6;
    }

    public final void a() {
        this.f2470j = null;
        this.f2474n = null;
        this.f2475o = null;
        this.f2476p = w1.b.e(0, 0, 0, 0);
        this.f2472l = o1.b.b(0, 0);
        this.f2471k = false;
    }

    public final void b(w1.c cVar) {
        long jA;
        w1.c cVar2 = this.f2469i;
        if (cVar != null) {
            int i4 = a.f2450b;
            jA = a.a(cVar.l(), cVar.i());
        } else {
            jA = a.f2449a;
        }
        if (cVar2 == null) {
            this.f2469i = cVar;
            this.f2468h = jA;
        } else if (cVar == null || this.f2468h != jA) {
            this.f2469i = cVar;
            this.f2468h = jA;
            a();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f2470j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j4 = this.f2468h;
        int i4 = a.f2450b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j4 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j4 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
