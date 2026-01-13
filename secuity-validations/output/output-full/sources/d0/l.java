package d0;

import android.os.Trace;
import i.f0;
import i.g0;
import i.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import v.a2;
import v.z1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public Set f1034a;

    /* renamed from: b, reason: collision with root package name */
    public g0.c f1035b;

    /* renamed from: c, reason: collision with root package name */
    public final x.e f1036c;

    /* renamed from: d, reason: collision with root package name */
    public g0 f1037d;

    /* renamed from: e, reason: collision with root package name */
    public x.e f1038e;

    /* renamed from: f, reason: collision with root package name */
    public final x.e f1039f;

    /* renamed from: g, reason: collision with root package name */
    public final x.e f1040g;

    /* renamed from: h, reason: collision with root package name */
    public g0 f1041h;

    /* renamed from: i, reason: collision with root package name */
    public f0 f1042i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f1043j;

    /* renamed from: k, reason: collision with root package name */
    public g0 f1044k;

    public l() {
        x.e eVar = new x.e(new a2[16]);
        this.f1036c = eVar;
        int i4 = n0.f1554a;
        this.f1037d = new g0();
        this.f1038e = eVar;
        this.f1039f = new x.e(new Object[16]);
        this.f1040g = new x.e(new o3.a[16]);
    }

    public final void a() {
        this.f1034a = null;
        this.f1035b = null;
        x.e eVar = this.f1036c;
        eVar.g();
        this.f1037d.b();
        this.f1038e = eVar;
        this.f1039f.g();
        this.f1040g.g();
        this.f1041h = null;
        this.f1042i = null;
        this.f1043j = null;
    }

    public final void b() {
        Set set = this.f1034a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                z1 z1Var = (z1) it.next();
                it.remove();
                z1Var.j();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void c() {
        Set set = this.f1034a;
        if (set == null) {
            return;
        }
        this.f1044k = null;
        x.e eVar = this.f1039f;
        if (eVar.f3743f != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                g0 g0Var = this.f1041h;
                int i4 = eVar.f3743f;
                while (true) {
                    i4--;
                    if (-1 >= i4) {
                        break;
                    }
                    Object obj = eVar.f3741d[i4];
                    try {
                        if (obj instanceof a2) {
                            z1 z1Var = ((a2) obj).f3137a;
                            set.remove(z1Var);
                            z1Var.e();
                        }
                        if (obj instanceof v.i) {
                            if (g0Var == null || !g0Var.c(obj)) {
                                ((v.i) obj).a();
                            } else {
                                ((v.i) obj).b();
                            }
                        }
                    } catch (Throwable th) {
                        g0.c cVar = this.f1035b;
                        if (cVar != null) {
                            a.a.K(th, new g0.b(0, cVar, obj));
                        }
                        throw th;
                    }
                }
            } finally {
            }
        }
        x.e eVar2 = this.f1036c;
        if (eVar2.f3743f != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = this.f1034a;
                if (set2 != null) {
                    Object[] objArr = eVar2.f3741d;
                    int i5 = eVar2.f3743f;
                    for (int i6 = 0; i6 < i5; i6++) {
                        a2 a2Var = (a2) objArr[i6];
                        z1 z1Var2 = a2Var.f3137a;
                        set2.remove(z1Var2);
                        try {
                            z1Var2.i();
                        } catch (Throwable th2) {
                            g0.c cVar2 = this.f1035b;
                            if (cVar2 != null) {
                                a.a.K(th2, new g0.b(0, cVar2, a2Var));
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void d(a2 a2Var) {
        if (this.f1037d.c(a2Var)) {
            this.f1037d.k(a2Var);
            if (!this.f1038e.j(a2Var)) {
                x.e eVar = this.f1036c;
                if (!eVar.j(a2Var)) {
                    Object[] objArr = eVar.f3741d;
                    int i4 = eVar.f3743f;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (((a2) objArr[i5]).f3137a instanceof h) {
                            throw null;
                        }
                    }
                }
            }
            Set set = this.f1034a;
            if (set == null) {
                return;
            } else {
                set.add(a2Var.f3137a);
            }
        }
        g0 g0Var = this.f1044k;
        if (g0Var == null || !g0Var.c(a2Var)) {
            this.f1039f.b(a2Var);
        }
    }

    public final void e(Set set, g0.c cVar) {
        a();
        this.f1034a = set;
        this.f1035b = cVar;
    }
}
