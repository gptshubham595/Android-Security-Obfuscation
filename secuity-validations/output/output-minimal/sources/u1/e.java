package u1;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import n1.d;
import n1.f2;
import n1.o2;
import n1.w;
import o1.i0;
import q1.h;
import q1.h0;
import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e implements w {

    /* renamed from: a, reason: collision with root package name */
    private final String f5096a;

    /* renamed from: b, reason: collision with root package name */
    private final o2 f5097b;

    /* renamed from: c, reason: collision with root package name */
    private final List f5098c;

    /* renamed from: d, reason: collision with root package name */
    private final List f5099d;

    /* renamed from: e, reason: collision with root package name */
    private final h.b f5100e;

    /* renamed from: f, reason: collision with root package name */
    private final y1.d f5101f;

    /* renamed from: g, reason: collision with root package name */
    private final i f5102g;

    /* renamed from: h, reason: collision with root package name */
    private final CharSequence f5103h;

    /* renamed from: i, reason: collision with root package name */
    private final i0 f5104i;

    /* renamed from: j, reason: collision with root package name */
    private t f5105j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f5106k;

    /* renamed from: l, reason: collision with root package name */
    private final int f5107l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    public e(String str, o2 o2Var, List list, List list2, h.b bVar, y1.d dVar) {
        Object obj;
        List arrayList;
        this.f5096a = str;
        this.f5097b = o2Var;
        this.f5098c = list;
        this.f5099d = list2;
        this.f5100e = bVar;
        this.f5101f = dVar;
        i iVar = new i(1, dVar.getDensity());
        this.f5102g = iVar;
        this.f5106k = !f.c(o2Var) ? false : ((Boolean) o.f5125a.a().getValue()).booleanValue();
        this.f5107l = f.d(o2Var.B(), o2Var.u());
        u3.r rVar = new u3.r() { // from class: u1.d
            @Override // u3.r
            public final Object m(Object obj2, Object obj3, Object obj4, Object obj5) {
                return e.e(this.f5095m, (q1.h) obj2, (q1.r) obj3, (q1.p) obj4, (q1.q) obj5);
            }
        };
        v1.e.e(iVar, o2Var.E());
        f2 f2VarM = o2Var.M();
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (((d.c) obj).g() instanceof f2) {
                break;
            } else {
                i5++;
            }
        }
        f2 f2VarA = v1.e.a(iVar, f2VarM, rVar, dVar, obj != null);
        if (f2VarA != null) {
            int size2 = this.f5098c.size() + 1;
            arrayList = new ArrayList(size2);
            int i6 = 0;
            while (i6 < size2) {
                arrayList.add(i6 == 0 ? new d.c(f2VarA, 0, this.f5096a.length()) : (d.c) this.f5098c.get(i6 - 1));
                i6++;
            }
        } else {
            arrayList = this.f5098c;
        }
        CharSequence charSequenceA = c.a(this.f5096a, this.f5102g.getTextSize(), this.f5097b, arrayList, this.f5099d, this.f5101f, rVar, this.f5106k);
        this.f5103h = charSequenceA;
        this.f5104i = new i0(charSequenceA, this.f5102g, this.f5107l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface e(e eVar, q1.h hVar, q1.r rVar, q1.p pVar, q1.q qVar) {
        t4 t4VarB = eVar.f5100e.b(hVar, rVar, pVar.i(), qVar.h());
        if (t4VarB instanceof h0.a) {
            Object value = ((h0.a) t4VarB).getValue();
            v3.n.c(value, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) value;
        }
        t tVar = new t(t4VarB, eVar.f5105j);
        eVar.f5105j = tVar;
        return tVar.a();
    }

    @Override // n1.w
    public float a() {
        return this.f5104i.j();
    }

    @Override // n1.w
    public boolean b() {
        t tVar = this.f5105j;
        if (tVar != null ? tVar.b() : false) {
            return true;
        }
        return !this.f5106k && f.c(this.f5097b) && ((Boolean) o.f5125a.a().getValue()).booleanValue();
    }

    @Override // n1.w
    public float c() {
        return this.f5104i.i();
    }

    public final CharSequence f() {
        return this.f5103h;
    }

    public final i0 g() {
        return this.f5104i;
    }

    public final o2 h() {
        return this.f5097b;
    }

    public final int i() {
        return this.f5107l;
    }

    public final i j() {
        return this.f5102g;
    }
}
