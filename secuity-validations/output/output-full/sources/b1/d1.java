package b1;

import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.WindowInsetsAnimation;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d1 implements c1.f1, e0.e, m2.p, w.j0, z3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f333d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334e;

    /* renamed from: f, reason: collision with root package name */
    public Object f335f;

    public /* synthetic */ d1(int i4, Object obj, Object obj2) {
        this.f333d = i4;
        this.f334e = obj;
        this.f335f = obj2;
    }

    public static void k(k0 k0Var) {
        if (k0Var.N > 0) {
            if (k0Var.G.f457d == e0.f346h && !k0Var.n() && !k0Var.o() && !k0Var.O && k0Var.G()) {
                h0.l lVar = k0Var.F.f381f;
                if ((lVar.f1357g & 256) != 0) {
                    while (lVar != null) {
                        if ((lVar.f1356f & 256) != 0) {
                            h0.l lVarE = lVar;
                            x.e eVar = null;
                            while (lVarE != null) {
                                if (lVarE instanceof e) {
                                    e eVar2 = (e) lVarE;
                                    l.o(eVar2, 256);
                                    p3.g.c(eVar2.f340r, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
                                    throw new ClassCastException();
                                }
                                if ((lVarE.f1356f & 256) != 0 && (lVarE instanceof k)) {
                                    int i4 = 0;
                                    for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                                        if ((lVar2.f1356f & 256) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                lVarE = lVar2;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new x.e(new h0.l[16]);
                                                }
                                                if (lVarE != null) {
                                                    eVar.b(lVarE);
                                                    lVarE = null;
                                                }
                                                eVar.b(lVar2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                lVarE = l.e(eVar);
                            }
                        }
                        if ((lVar.f1357g & 256) == 0) {
                            break;
                        } else {
                            lVar = lVar.f1359i;
                        }
                    }
                }
            }
            k0Var.M = false;
            x.e eVarV = k0Var.v();
            Object[] objArr = eVarV.f3741d;
            int i5 = eVarV.f3743f;
            for (int i6 = 0; i6 < i5; i6++) {
                k((k0) objArr[i6]);
            }
        }
    }

    @Override // m2.p
    public Object b() {
        return (m2.x) this.f334e;
    }

    @Override // z3.e
    public Object c(z3.f fVar, h3.d dVar) {
        Object objC = ((a4.l) this.f334e).c(new a4.a0(new p3.l(), fVar, (v.u1) this.f335f), dVar);
        return objC == i3.a.f1753d ? objC : d3.n.f1059a;
    }

    @Override // e0.e
    public Object d(e0.a aVar, Object obj) {
        return ((o3.e) this.f334e).g(aVar, obj);
    }

    @Override // c1.f1
    public void e(View view, float[] fArr) {
        n0.v.k(fArr);
        n(view, fArr);
    }

    @Override // m2.p
    public boolean f(CharSequence charSequence, int i4, int i5, m2.u uVar) {
        if ((uVar.f2235c & 4) > 0) {
            return true;
        }
        if (((m2.x) this.f334e) == null) {
            this.f334e = new m2.x(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((a2.b) this.f335f).getClass();
        ((m2.x) this.f334e).setSpan(new m2.v(uVar), i4, i5, 33);
        return true;
    }

    public boolean g(long j4) {
        Object obj;
        List list = (List) ((d1) this.f335f).f334e;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (o1.b.i(((v0.l) obj).f3501a, j4)) {
                break;
            }
            i4++;
        }
        v0.l lVar = (v0.l) obj;
        if (lVar != null) {
            return lVar.f3508h;
        }
        return false;
    }

    public Bundle h(String str) {
        p3.g.e(str, "key");
        x2.a aVar = (x2.a) this.f334e;
        if (!aVar.f3758g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = aVar.f3757f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleP = bundle.containsKey(str) ? o.d.p(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            aVar.f3757f = null;
        }
        return bundleP;
    }

    @Override // w.j0
    public List i(Integer num) {
        List listI = ((w.j0) this.f334e).i(null);
        v.f2 f2Var = (v.f2) this.f335f;
        int i4 = f2Var.f3218v;
        return i4 < 0 ? listI : e3.m.f0(r3.a.i(f2Var, num, i4, Integer.valueOf(f2Var.D(f2Var.f3198b, i4))), listI);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT >= 34 ? i2.b.e(r5) : true) == false) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0850 A[LOOP:9: B:379:0x0833->B:390:0x0850, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0c0f  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0856 A[EDGE_INSN: B:591:0x0856->B:392:0x0856 BREAK  A[LOOP:9: B:379:0x0833->B:390:0x0850], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v84, types: [e3.u] */
    /* JADX WARN: Type inference failed for: r2v85, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v86, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i2.g j(int r47) {
        /*
            Method dump skipped, instructions count: 3122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.d1.j(int):i2.g");
    }

    public void l(String str, v2.d dVar) {
        p3.g.e(dVar, "provider");
        x2.a aVar = (x2.a) this.f334e;
        synchronized (aVar.f3754c) {
            if (aVar.f3755d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            aVar.f3755d.put(str, dVar);
        }
    }

    public void m() throws NoSuchMethodException, SecurityException {
        if (!((x2.a) this.f334e).f3759h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        v2.a aVar = (v2.a) this.f335f;
        if (aVar == null) {
            aVar = new v2.a(this);
        }
        this.f335f = aVar;
        try {
            androidx.lifecycle.l.class.getDeclaredConstructor(null);
            v2.a aVar2 = (v2.a) this.f335f;
            if (aVar2 != null) {
                aVar2.f3558a.add(androidx.lifecycle.l.class.getName());
            }
        } catch (NoSuchMethodException e4) {
            throw new IllegalArgumentException("Class " + androidx.lifecycle.l.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e4);
        }
    }

    public void n(View view, float[] fArr) {
        View view2;
        float[] fArr2 = (float[]) this.f334e;
        Object parent = view.getParent();
        if (parent instanceof View) {
            n((View) parent, fArr);
            float f4 = -view.getScrollX();
            float f5 = -view.getScrollY();
            n0.v.k(fArr2);
            if (fArr2.length >= 16) {
                float f6 = (fArr2[8] * 0.0f) + (fArr2[4] * f5) + (fArr2[0] * f4) + fArr2[12];
                float f7 = (fArr2[9] * 0.0f) + (fArr2[5] * f5) + (fArr2[1] * f4) + fArr2[13];
                float f8 = (fArr2[10] * 0.0f) + (fArr2[6] * f5) + (fArr2[2] * f4) + fArr2[14];
                float f9 = (fArr2[11] * 0.0f) + (fArr2[7] * f5) + (fArr2[3] * f4) + fArr2[15];
                fArr2[12] = f6;
                fArr2[13] = f7;
                fArr2[14] = f8;
                fArr2[15] = f9;
            }
            c1.k0.q(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            n0.v.k(fArr2);
            if (fArr2.length >= 16) {
                float f10 = (fArr2[8] * 0.0f) + (fArr2[4] * top) + (fArr2[0] * left) + fArr2[12];
                float f11 = (fArr2[9] * 0.0f) + (fArr2[5] * top) + (fArr2[1] * left) + fArr2[13];
                float f12 = (fArr2[10] * 0.0f) + (fArr2[6] * top) + (fArr2[2] * left) + fArr2[14];
                float f13 = (fArr2[11] * 0.0f) + (fArr2[7] * top) + (fArr2[3] * left) + fArr2[15];
                fArr2[12] = f10;
                fArr2[13] = f11;
                fArr2[14] = f12;
                fArr2[15] = f13;
            }
            c1.k0.q(fArr, fArr2);
            view2 = view;
        } else {
            int[] iArr = (int[]) this.f335f;
            view2 = view;
            view2.getLocationInWindow(iArr);
            float f14 = -view2.getScrollX();
            float f15 = -view2.getScrollY();
            n0.v.k(fArr2);
            if (fArr2.length >= 16) {
                float f16 = (fArr2[8] * 0.0f) + (fArr2[4] * f15) + (fArr2[0] * f14) + fArr2[12];
                float f17 = (fArr2[9] * 0.0f) + (fArr2[5] * f15) + (fArr2[1] * f14) + fArr2[13];
                float f18 = (fArr2[10] * 0.0f) + (fArr2[6] * f15) + (fArr2[2] * f14) + fArr2[14];
                float f19 = (fArr2[11] * 0.0f) + (fArr2[7] * f15) + (fArr2[3] * f14) + fArr2[15];
                fArr2[12] = f16;
                fArr2[13] = f17;
                fArr2[14] = f18;
                fArr2[15] = f19;
            }
            c1.k0.q(fArr, fArr2);
            float f20 = iArr[0];
            float f21 = iArr[1];
            n0.v.k(fArr2);
            if (fArr2.length >= 16) {
                float f22 = (fArr2[8] * 0.0f) + (fArr2[4] * f21) + (fArr2[0] * f20) + fArr2[12];
                float f23 = (fArr2[9] * 0.0f) + (fArr2[5] * f21) + (fArr2[1] * f20) + fArr2[13];
                float f24 = (fArr2[10] * 0.0f) + (fArr2[6] * f21) + (fArr2[2] * f20) + fArr2[14];
                float f25 = (fArr2[11] * 0.0f) + (fArr2[7] * f21) + (fArr2[3] * f20) + fArr2[15];
                fArr2[12] = f22;
                fArr2[13] = f23;
                fArr2[14] = f24;
                fArr2[15] = f25;
            }
            c1.k0.q(fArr, fArr2);
        }
        Matrix matrix = view2.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        n0.v.l(fArr2, matrix);
        c1.k0.q(fArr, fArr2);
    }

    public void o(v.x0 x0Var) {
        Object objG = ((i.f0) this.f335f).g(x0Var);
        if (objG != null) {
            if (!(objG instanceof i.b0)) {
                throw new ClassCastException();
            }
            i.b0 b0Var = (i.b0) objG;
            Object[] objArr = b0Var.f1470a;
            if (b0Var.f1471b <= 0) {
                return;
            }
            p3.g.c(objArr[0], "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
            throw new ClassCastException();
        }
    }

    public String toString() {
        switch (this.f333d) {
            case 6:
                return "Bounds{lower=" + ((c2.b) this.f334e) + " upper=" + ((c2.b) this.f335f) + "}";
            default:
                return super.toString();
        }
    }

    public d1(x2.a aVar, int i4) {
        this.f333d = i4;
        switch (i4) {
            case 14:
                this.f334e = aVar;
                this.f335f = new d1(aVar, 13);
                break;
            default:
                this.f334e = aVar;
                break;
        }
    }

    public d1(int i4) {
        this.f333d = i4;
        switch (i4) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f334e = new i2.i(this);
                    break;
                } else {
                    this.f334e = new i2.h(this);
                    break;
                }
            case 4:
                this.f334e = new x.e(new Reference[16]);
                this.f335f = new ReferenceQueue();
                break;
            case 9:
                this.f334e = new a2.b(24);
                this.f335f = new i.r(16);
                break;
            case 10:
                this.f334e = new i.f0();
                this.f335f = new i.f0();
                break;
            default:
                this.f334e = new x.e(new k0[16]);
                break;
        }
    }

    public d1(WindowInsetsAnimation.Bounds bounds) {
        this.f333d = 6;
        this.f334e = c2.b.d(bounds.getLowerBound());
        this.f335f = c2.b.d(bounds.getUpperBound());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d1(c1.d0 d0Var) {
        this(2);
        this.f333d = 2;
        this.f335f = d0Var;
    }

    public d1(float[] fArr) {
        this.f333d = 3;
        this.f334e = fArr;
        this.f335f = new int[2];
    }
}
