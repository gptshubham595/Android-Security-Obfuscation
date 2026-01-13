package b1;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f307f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, Object obj) {
        super(1);
        this.f306e = i4;
        this.f307f = obj;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [b1.b, z0.d0] */
    @Override // o3.c
    public final Object h(Object obj) {
        int i4 = this.f306e;
        d2 d2Var = d2.f337e;
        d2 d2Var2 = d2.f336d;
        d3.n nVar = d3.n.f1059a;
        Object obj2 = this.f307f;
        switch (i4) {
            case 0:
                b bVar = (b) obj;
                l0 l0Var = (l0) obj2;
                if (bVar.j()) {
                    if (bVar.a().f441b) {
                        bVar.h();
                    }
                    for (Map.Entry entry : bVar.a().f446g.entrySet()) {
                        l0.a(l0Var, (z0.h) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.E());
                    }
                    k1 k1Var = bVar.E().f430s;
                    p3.g.b(k1Var);
                    while (!k1Var.equals(l0Var.f440a.E())) {
                        for (z0.h hVar : l0Var.b(k1Var).keySet()) {
                            l0.a(l0Var, hVar, l0Var.c(k1Var, hVar), k1Var);
                        }
                        k1Var = k1Var.f430s;
                        p3.g.b(k1Var);
                    }
                }
                return nVar;
            case 1:
                ((x.e) obj2).b((h0.k) obj);
                return Boolean.TRUE;
            case 2:
                ((p3.n) obj2).f2530d = (l0.m) obj;
                return Boolean.TRUE;
            case 3:
                return Boolean.valueOf(((i.l) obj2).a(((i1.m) obj).f1677g));
            case 4:
                return Boolean.valueOf(c1.k0.c((i1.m) obj, (Resources) obj2));
            case 5:
                ((v.y0) obj2).setValue(new Configuration((Configuration) obj));
                return nVar;
            case 6:
                return new c1.m0((c1.o1) obj2);
            case 7:
                if (c1.v1.f866b.compareAndSet(false, true)) {
                    ((y3.c) obj2).l(nVar);
                }
                return nVar;
            case 8:
                p0.d dVar = (p0.d) obj;
                n0.j jVarP = dVar.A().p();
                o3.e eVar = ((c1.w1) obj2).f931g;
                if (eVar != null) {
                    eVar.g(jVarP, (q0.b) dVar.A().f450b);
                }
                return nVar;
            case 9:
                return obj == ((e3.a) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 10:
                Map.Entry entry2 = (Map.Entry) obj;
                p3.g.e(entry2, "it");
                e3.f fVar = (e3.f) obj2;
                StringBuilder sb = new StringBuilder();
                Object key = entry2.getKey();
                sb.append(key == fVar ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry2.getValue();
                sb.append(value != fVar ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 11:
                t3.c[] cVarArr = i1.t.f1731a;
                ((i1.i) obj).d(i1.r.f1703a, r3.a.E((String) obj2));
                return nVar;
            case 12:
                k0.e eVar2 = (k0.e) obj;
                if (!eVar2.f1367q) {
                    return d2Var;
                }
                if (eVar2.f1863s != null) {
                    y0.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                eVar2.f1863s = null;
                p3.l lVar = (p3.l) obj2;
                lVar.f2528d = lVar.f2528d;
                return d2Var2;
            case 13:
                k0.e eVar3 = (k0.e) obj;
                if (!eVar3.f1354d.f1367q) {
                    return d2Var;
                }
                k0.e eVar4 = eVar3.f1863s;
                if (eVar4 != null) {
                    a aVar = new a(13, (a1.d) obj2);
                    if (aVar.h(eVar4) == d2Var2) {
                        l.s(eVar4, aVar);
                    }
                }
                eVar3.f1863s = null;
                eVar3.f1862r = null;
                return d2Var2;
            case 14:
                n0.w wVar = (n0.w) obj;
                n0.z zVar = (n0.z) obj2;
                float f4 = zVar.f2303r;
                if (wVar.f2284e != f4) {
                    wVar.f2283d |= 1;
                    wVar.f2284e = f4;
                }
                float f5 = zVar.f2304s;
                if (wVar.f2285f != f5) {
                    wVar.f2283d |= 2;
                    wVar.f2285f = f5;
                }
                float f6 = zVar.f2305t;
                if (wVar.f2286g != f6) {
                    wVar.f2283d |= 4;
                    wVar.f2286g = f6;
                }
                float f7 = zVar.f2306u;
                if (wVar.f2287h != f7) {
                    wVar.f2283d |= 32;
                    wVar.f2287h = f7;
                }
                float f8 = zVar.f2307v;
                if (wVar.f2290k != f8) {
                    wVar.f2283d |= 2048;
                    wVar.f2290k = f8;
                }
                long j4 = zVar.f2308w;
                long j5 = wVar.f2291l;
                int i5 = n0.a0.f2251b;
                if (j5 != j4) {
                    wVar.f2283d |= 4096;
                    wVar.f2291l = j4;
                }
                n0.y yVar = zVar.f2309x;
                if (!p3.g.a(wVar.f2292m, yVar)) {
                    wVar.f2283d |= 8192;
                    wVar.f2292m = yVar;
                }
                boolean z4 = zVar.f2310y;
                if (wVar.f2293n != z4) {
                    wVar.f2283d |= 16384;
                    wVar.f2293n = z4;
                }
                long j6 = zVar.f2311z;
                if (!n0.l.c(wVar.f2288i, j6)) {
                    wVar.f2283d |= 64;
                    wVar.f2288i = j6;
                }
                long j7 = zVar.A;
                if (!n0.l.c(wVar.f2289j, j7)) {
                    wVar.f2283d |= 128;
                    wVar.f2289j = j7;
                }
                int i6 = zVar.B;
                if (wVar.f2297r != i6) {
                    wVar.f2283d |= 524288;
                    wVar.f2297r = i6;
                }
                return nVar;
            case 15:
                p0.d dVar2 = (p0.d) obj;
                q0.b bVar2 = (q0.b) obj2;
                n0.g gVar = bVar2.f2554l;
                if (bVar2.f2556n && bVar2.f2565w && gVar != null) {
                    m mVarA = dVar2.A();
                    long jQ = mVarA.q();
                    mVarA.p().b();
                    try {
                        ((m) ((a1.d) mVarA.f449a).f37e).p().g(gVar);
                        bVar2.c(dVar2);
                    } finally {
                        mVarA.p().a();
                        mVarA.z(jQ);
                    }
                } else {
                    bVar2.c(dVar2);
                }
                return nVar;
            case 16:
                s3.d dVar3 = (s3.d) obj;
                p3.g.e(dVar3, "it");
                CharSequence charSequence = (CharSequence) obj2;
                p3.g.e(charSequence, "<this>");
                return charSequence.subSequence(dVar3.f2871d, dVar3.f2872e + 1).toString();
            default:
                z0.c0 c0Var = (z0.c0) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    z0.c0.m(c0Var, (z0.d0) arrayList.get(i7));
                }
                return nVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(a1.d dVar, k0.e eVar, p3.l lVar) {
        super(1);
        this.f306e = 12;
        this.f307f = lVar;
    }
}
