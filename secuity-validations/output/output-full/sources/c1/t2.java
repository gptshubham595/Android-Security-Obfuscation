package c1;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t2 implements androidx.lifecycle.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4.c f841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v.y1 f843f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p3.n f844g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f845h;

    public t2(b4.c cVar, y0 y0Var, v.y1 y1Var, p3.n nVar, View view) {
        this.f841d = cVar;
        this.f842e = y0Var;
        this.f843f = y1Var;
        this.f844g = nVar;
        this.f845h = view;
    }

    @Override // androidx.lifecycle.s
    public final void b(androidx.lifecycle.u uVar, androidx.lifecycle.o oVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z4;
        w3.f fVarT = null;
        switch (q2.f809a[oVar.ordinal()]) {
            case 1:
                w3.u.i(this.f841d, null, new s2(this.f844g, this.f843f, uVar, this, this.f845h, null), 1);
                return;
            case 2:
                y0 y0Var = this.f842e;
                if (y0Var != null) {
                    v.r0 r0Var = (v.r0) y0Var.f959f;
                    synchronized (r0Var.f3332a) {
                        try {
                            synchronized (r0Var.f3332a) {
                                z4 = r0Var.f3335d;
                            }
                            if (!z4) {
                                ArrayList arrayList = r0Var.f3333b;
                                r0Var.f3333b = r0Var.f3334c;
                                r0Var.f3334c = arrayList;
                                r0Var.f3335d = true;
                                int size = arrayList.size();
                                for (int i4 = 0; i4 < size; i4++) {
                                    ((h3.d) arrayList.get(i4)).n(d3.n.f1059a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                v.y1 y1Var = this.f843f;
                synchronized (y1Var.f3426b) {
                    if (y1Var.f3443s) {
                        y1Var.f3443s = false;
                        fVarT = y1Var.t();
                    }
                }
                if (fVarT != null) {
                    ((w3.g) fVarT).n(d3.n.f1059a);
                    return;
                }
                return;
            case 3:
                v.y1 y1Var2 = this.f843f;
                synchronized (y1Var2.f3426b) {
                    y1Var2.f3443s = true;
                }
                return;
            case 4:
                this.f843f.s();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new d3.d();
        }
    }
}
