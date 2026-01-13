package c1;

import android.R;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k0 implements g2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class[] f729a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean a(i1.m mVar) {
        i1.i iVarK = mVar.k();
        return !iVarK.f1665d.c(i1.r.f1711i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0030, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005a, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.view.View b(android.view.View r4, android.view.View r5, int r6) {
        /*
            r0 = 1
            r1 = -1
            r2 = 0
            if (r6 == r0) goto L32
            r0 = 2
            if (r6 == r0) goto L9
            goto L38
        L9:
            int r6 = r4.getNextFocusForwardId()
            if (r6 != r1) goto L10
            goto L38
        L10:
            c1.t1 r0 = new c1.t1
            r0.<init>(r6)
            r6 = r2
        L16:
            android.view.View r6 = h(r4, r0, r6)
            if (r6 != 0) goto L31
            if (r4 != r5) goto L1f
            goto L31
        L1f:
            android.view.ViewParent r6 = r4.getParent()
            if (r6 == 0) goto L30
            boolean r1 = r6 instanceof android.view.View
            if (r1 != 0) goto L2a
            goto L30
        L2a:
            android.view.View r6 = (android.view.View) r6
            r3 = r6
            r6 = r4
            r4 = r3
            goto L16
        L30:
            return r2
        L31:
            return r6
        L32:
            int r6 = r4.getId()
            if (r6 != r1) goto L39
        L38:
            return r2
        L39:
            c1.p0 r6 = new c1.p0
            r0 = 4
            r6.<init>(r0, r5, r4)
            r0 = r2
        L40:
            android.view.View r0 = h(r4, r6, r0)
            if (r0 != 0) goto L5b
            if (r4 != r5) goto L49
            goto L5b
        L49:
            android.view.ViewParent r0 = r4.getParent()
            if (r0 == 0) goto L5a
            boolean r1 = r0 instanceof android.view.View
            if (r1 != 0) goto L54
            goto L5a
        L54:
            android.view.View r0 = (android.view.View) r0
            r3 = r0
            r0 = r4
            r4 = r3
            goto L40
        L5a:
            return r2
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.k0.b(android.view.View, android.view.View, int):android.view.View");
    }

    public static final boolean c(i1.m mVar, Resources resources) {
        Object objG = mVar.f1674d.f1665d.g(i1.r.f1703a);
        b1.k0 k0Var = null;
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        boolean z4 = ((list != null ? (String) e3.m.a0(list) : null) == null && k(mVar) == null && j(mVar, resources) == null && !i(mVar)) ? false : true;
        if (!i1.p.e(mVar)) {
            if (!mVar.f1674d.f1667f) {
                if (!mVar.f1675e && mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0).isEmpty()) {
                    b1.k0 k0VarR = mVar.f1673c.r();
                    while (true) {
                        if (k0VarR != null) {
                            i1.i iVarT = k0VarR.t();
                            if (iVarT != null && iVarT.f1667f) {
                                k0Var = k0VarR;
                                break;
                            }
                            k0VarR = k0VarR.r();
                        } else {
                            break;
                        }
                    }
                    if (k0Var != null || !z4) {
                    }
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final void d(View view, ArrayList arrayList, boolean z4) {
        int i4;
        boolean z5 = view.getVisibility() == 0 && view.isFocusable() && view.isEnabled() && view.getWidth() > 0 && view.getHeight() > 0 && (!z4 || view.isFocusableInTouchMode());
        if (!(view instanceof ViewGroup)) {
            if (z5) {
                arrayList.add(view);
                return;
            }
            return;
        }
        int size = arrayList.size();
        ViewGroup viewGroup = (ViewGroup) view;
        boolean z6 = viewGroup.getDescendantFocusability() == 131072;
        if (z5 && z6) {
            arrayList.add(view);
        }
        if (viewGroup.getDescendantFocusability() != 393216) {
            int childCount = viewGroup.getChildCount();
            View[] viewArr = new View[childCount];
            for (int i5 = 0; i5 < childCount; i5++) {
                viewArr[i5] = viewGroup.getChildAt(i5);
            }
            i.b0 b0Var = u1.f848a;
            boolean z7 = viewGroup.getLayoutDirection() == 1;
            b1.a0 a0Var = u1.f853f;
            i.b0 b0Var2 = u1.f848a;
            i.f0 f0Var = u1.f851d;
            if (childCount < 2) {
                i4 = 0;
            } else {
                int i6 = childCount - b0Var2.f1471b;
                i4 = 0;
                for (int i7 = 0; i7 < i6; i7++) {
                    b0Var2.a(new Rect());
                }
                for (int i8 = 0; i8 < childCount; i8++) {
                    View view2 = viewArr[i8];
                    int i9 = u1.f849b;
                    u1.f849b = i9 + 1;
                    Rect rect = (Rect) b0Var2.e(i9);
                    view2.getDrawingRect(rect);
                    viewGroup.offsetDescendantRectToMyCoords(view2, rect);
                    f0Var.l(view2, rect);
                }
                b1.a0 a0Var2 = u1.f852e;
                p3.g.e(a0Var2, "comparator");
                if (childCount > 1) {
                    Arrays.sort(viewArr, a0Var2);
                }
                Object objG = f0Var.g(viewArr[0]);
                p3.g.b(objG);
                int iMax = ((Rect) objG).bottom;
                u1.f850c = z7 ? -1 : 1;
                int i10 = 0;
                for (int i11 = 0; i11 < childCount; i11++) {
                    Object objG2 = f0Var.g(viewArr[i11]);
                    p3.g.b(objG2);
                    Rect rect2 = (Rect) objG2;
                    if (rect2.top >= iMax) {
                        if (i11 - i10 > 1) {
                            e3.l.X(viewArr, a0Var, i10, i11);
                        }
                        iMax = rect2.bottom;
                        i10 = i11;
                    } else {
                        iMax = Math.max(iMax, rect2.bottom);
                    }
                }
                if (childCount - i10 > 1) {
                    e3.l.X(viewArr, a0Var, i10, childCount);
                }
                u1.f849b = 0;
                f0Var.a();
            }
            for (int i12 = i4; i12 < childCount; i12++) {
                d(viewArr[i12], arrayList, z4);
            }
        }
        if (z5 && !z6 && size == arrayList.size()) {
            arrayList.add(view);
        }
    }

    public static final void e(i1.m mVar, i2.g gVar) {
        i1.i iVar = mVar.f1674d;
        i.f0 f0Var = iVar.f1665d;
        Object objG = iVar.f1665d.g(i1.r.f1724v);
        if (objG == null) {
            objG = null;
        }
        if (a(mVar)) {
            Object objG2 = f0Var.g(i1.h.f1660v);
            if (objG2 == null) {
                objG2 = null;
            }
            i1.a aVar = (i1.a) objG2;
            if (aVar != null) {
                gVar.a(new i2.d(null, R.id.accessibilityActionPageUp, aVar.f1630a, null));
            }
            Object objG3 = f0Var.g(i1.h.f1662x);
            if (objG3 == null) {
                objG3 = null;
            }
            i1.a aVar2 = (i1.a) objG3;
            if (aVar2 != null) {
                gVar.a(new i2.d(null, R.id.accessibilityActionPageDown, aVar2.f1630a, null));
            }
            Object objG4 = f0Var.g(i1.h.f1661w);
            if (objG4 == null) {
                objG4 = null;
            }
            i1.a aVar3 = (i1.a) objG4;
            if (aVar3 != null) {
                gVar.a(new i2.d(null, R.id.accessibilityActionPageLeft, aVar3.f1630a, null));
            }
            Object objG5 = f0Var.g(i1.h.f1663y);
            if (objG5 == null) {
                objG5 = null;
            }
            i1.a aVar4 = (i1.a) objG5;
            if (aVar4 != null) {
                gVar.a(new i2.d(null, R.id.accessibilityActionPageRight, aVar4.f1630a, null));
            }
        }
    }

    public static final boolean f(Object obj) {
        if (obj instanceof f0.q) {
            f0.q qVar = (f0.q) obj;
            if (qVar.d() == v.u0.f3365f || qVar.d() == v.u0.f3368i || qVar.d() == v.u0.f3366g) {
                Object value = qVar.getValue();
                if (value == null) {
                    return true;
                }
                return f(value);
            }
        } else {
            if ((obj instanceof d3.c) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i4 = 0; i4 < 7; i4++) {
                if (f729a[i4].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final float g(float[] fArr, int i4, float[] fArr2, int i5) {
        int i6 = i4 * 4;
        return (fArr[i6 + 3] * fArr2[12 + i5]) + (fArr[i6 + 2] * fArr2[8 + i5]) + (fArr[i6 + 1] * fArr2[4 + i5]) + (fArr[i6] * fArr2[i5]);
    }

    public static final View h(View view, o3.c cVar, View view2) {
        View viewH;
        if (((Boolean) cVar.h(view)).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt != view2 && (viewH = h(childAt, cVar, view2)) != null) {
                return viewH;
            }
        }
        return null;
    }

    public static final boolean i(i1.m mVar) {
        i1.i iVar = mVar.f1674d;
        i1.u uVar = i1.r.f1703a;
        k1.a aVar = (k1.a) i1.p.d(iVar, i1.r.F);
        i1.i iVar2 = mVar.f1674d;
        boolean z4 = aVar != null;
        if (((Boolean) i1.p.d(iVar2, i1.r.E)) != null) {
            return true;
        }
        return z4;
    }

    public static final String j(i1.m mVar, Resources resources) {
        int iOrdinal;
        i1.i iVar = mVar.f1674d;
        i1.i iVar2 = mVar.f1674d;
        Object objG = iVar.f1665d.g(i1.r.f1704b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        i.f0 f0Var = iVar2.f1665d;
        Object objG2 = f0Var.g(i1.r.F);
        if (objG2 == null) {
            objG2 = null;
        }
        k1.a aVar = (k1.a) objG2;
        Object objG3 = f0Var.g(i1.r.f1724v);
        if (objG3 == null) {
            objG3 = null;
        }
        if (aVar != null && (iOrdinal = aVar.ordinal()) != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new d3.d();
            }
            if (objG == null) {
                objG = resources.getString(com.example.sample.R.string.indeterminate);
            }
        }
        Object objG4 = f0Var.g(i1.r.E);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (objG == null) {
                objG = zBooleanValue ? resources.getString(com.example.sample.R.string.selected) : resources.getString(com.example.sample.R.string.not_selected);
            }
        }
        Object objG5 = f0Var.g(i1.r.f1705c);
        if (objG5 == null) {
            objG5 = null;
        }
        i1.f fVar = (i1.f) objG5;
        if (fVar != null) {
            if (fVar != i1.f.f1637b) {
                if (objG == null) {
                    objG = resources.getString(com.example.sample.R.string.template_percent, 0);
                }
            } else if (objG == null) {
                objG = resources.getString(com.example.sample.R.string.in_progress);
            }
        }
        i1.u uVar = i1.r.C;
        if (f0Var.c(uVar)) {
            i.f0 f0Var2 = new i1.m(mVar.f1671a, true, mVar.f1673c, iVar2).k().f1665d;
            Object objG6 = f0Var2.g(i1.r.f1703a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = f0Var2.g(i1.r.f1727y);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = f0Var2.g(uVar);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = resources.getString(com.example.sample.R.string.state_empty);
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final l1.e k(i1.m mVar) {
        i1.i iVar = mVar.f1674d;
        i1.u uVar = i1.r.f1703a;
        l1.e eVar = (l1.e) i1.p.d(iVar, i1.r.C);
        List list = (List) i1.p.d(mVar.f1674d, i1.r.f1727y);
        return eVar == null ? list != null ? (l1.e) e3.m.a0(list) : null : eVar;
    }

    public static boolean l() {
        try {
            if (w.I0 == null) {
                w.I0 = Class.forName("android.os.SystemProperties");
            }
            if (w.J0 == null) {
                Class cls = w.I0;
                w.J0 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
            }
            Method method = w.J0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return p3.g.a(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final l1.d0 m(i1.i iVar) {
        o3.c cVar;
        ArrayList arrayList = new ArrayList();
        Object objG = iVar.f1665d.g(i1.h.f1639a);
        if (objG == null) {
            objG = null;
        }
        i1.a aVar = (i1.a) objG;
        if (aVar == null || (cVar = (o3.c) aVar.f1631b) == null || !((Boolean) cVar.h(arrayList)).booleanValue()) {
            return null;
        }
        return (l1.d0) arrayList.get(0);
    }

    public static final boolean n(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        float f11 = fArr[7];
        float f12 = fArr[8];
        float f13 = fArr[9];
        float f14 = fArr[10];
        float f15 = fArr[11];
        float f16 = fArr[12];
        float f17 = fArr[13];
        float f18 = fArr[14];
        float f19 = fArr[15];
        float f20 = (f4 * f9) - (f5 * f8);
        float f21 = (f4 * f10) - (f6 * f8);
        float f22 = (f4 * f11) - (f7 * f8);
        float f23 = (f5 * f10) - (f6 * f9);
        float f24 = (f5 * f11) - (f7 * f9);
        float f25 = (f6 * f11) - (f7 * f10);
        float f26 = (f12 * f17) - (f13 * f16);
        float f27 = (f12 * f18) - (f14 * f16);
        float f28 = (f12 * f19) - (f15 * f16);
        float f29 = (f13 * f18) - (f14 * f17);
        float f30 = (f13 * f19) - (f15 * f17);
        float f31 = (f14 * f19) - (f15 * f18);
        float f32 = (f25 * f26) + (((f23 * f28) + ((f22 * f29) + ((f20 * f31) - (f21 * f30)))) - (f24 * f27));
        if (f32 != 0.0f) {
            float f33 = 1.0f / f32;
            fArr2[0] = ((f11 * f29) + ((f9 * f31) - (f10 * f30))) * f33;
            fArr2[1] = (((f6 * f30) + ((-f5) * f31)) - (f7 * f29)) * f33;
            fArr2[2] = ((f19 * f23) + ((f17 * f25) - (f18 * f24))) * f33;
            fArr2[3] = (((f14 * f24) + ((-f13) * f25)) - (f15 * f23)) * f33;
            float f34 = -f8;
            fArr2[4] = (((f10 * f28) + (f34 * f31)) - (f11 * f27)) * f33;
            fArr2[5] = ((f7 * f27) + ((f31 * f4) - (f6 * f28))) * f33;
            float f35 = -f16;
            fArr2[6] = (((f18 * f22) + (f35 * f25)) - (f19 * f21)) * f33;
            fArr2[7] = ((f15 * f21) + ((f25 * f12) - (f14 * f22))) * f33;
            fArr2[8] = ((f11 * f26) + ((f8 * f30) - (f9 * f28))) * f33;
            fArr2[9] = (((f28 * f5) + ((-f4) * f30)) - (f7 * f26)) * f33;
            fArr2[10] = ((f19 * f20) + ((f16 * f24) - (f17 * f22))) * f33;
            fArr2[11] = (((f22 * f13) + ((-f12) * f24)) - (f15 * f20)) * f33;
            fArr2[12] = (((f9 * f27) + (f34 * f29)) - (f10 * f26)) * f33;
            fArr2[13] = ((f6 * f26) + ((f4 * f29) - (f5 * f27))) * f33;
            fArr2[14] = (((f17 * f21) + (f35 * f23)) - (f18 * f20)) * f33;
            fArr2[15] = ((f14 * f20) + ((f12 * f23) - (f13 * f21))) * f33;
        }
        return !(f32 == 0.0f);
    }

    public static final boolean o(n0.g gVar, float f4, float f5) {
        float f6 = f4 - 0.005f;
        float f7 = f5 - 0.005f;
        float f8 = f4 + 0.005f;
        float f9 = f5 + 0.005f;
        n0.g gVarA = n0.h.a();
        if (Float.isNaN(f6) || Float.isNaN(f7) || Float.isNaN(f8) || Float.isNaN(f9)) {
            n0.h.b("Invalid rectangle, make sure no value is NaN");
        }
        if (gVarA.f2263b == null) {
            gVarA.f2263b = new RectF();
        }
        RectF rectF = gVarA.f2263b;
        p3.g.b(rectF);
        rectF.set(f6, f7, f8, f9);
        Path path = gVarA.f2262a;
        RectF rectF2 = gVarA.f2263b;
        p3.g.b(rectF2);
        path.addRect(rectF2, Path.Direction.CCW);
        n0.g gVarA2 = n0.h.a();
        gVarA2.getClass();
        Path.Op op = Path.Op.INTERSECT;
        Path path2 = gVarA2.f2262a;
        if (!(gVar instanceof n0.g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path3 = gVar.f2262a;
        if (!(gVarA instanceof n0.g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path2.op(path3, gVarA.f2262a, op);
        boolean zIsEmpty = gVarA2.f2262a.isEmpty();
        gVarA2.b();
        gVarA.b();
        return !zIsEmpty;
    }

    public static final boolean p(float f4, float f5, float f6, float f7, long j4) {
        float f8 = f4 - f6;
        float f9 = f5 - f7;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        return ((f9 * f9) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f8 * f8) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static final void q(float[] fArr, float[] fArr2) {
        float fG = g(fArr2, 0, fArr, 0);
        float fG2 = g(fArr2, 0, fArr, 1);
        float fG3 = g(fArr2, 0, fArr, 2);
        float fG4 = g(fArr2, 0, fArr, 3);
        float fG5 = g(fArr2, 1, fArr, 0);
        float fG6 = g(fArr2, 1, fArr, 1);
        float fG7 = g(fArr2, 1, fArr, 2);
        float fG8 = g(fArr2, 1, fArr, 3);
        float fG9 = g(fArr2, 2, fArr, 0);
        float fG10 = g(fArr2, 2, fArr, 1);
        float fG11 = g(fArr2, 2, fArr, 2);
        float fG12 = g(fArr2, 2, fArr, 3);
        float fG13 = g(fArr2, 3, fArr, 0);
        float fG14 = g(fArr2, 3, fArr, 1);
        float fG15 = g(fArr2, 3, fArr, 2);
        float fG16 = g(fArr2, 3, fArr, 3);
        fArr[0] = fG;
        fArr[1] = fG2;
        fArr[2] = fG3;
        fArr[3] = fG4;
        fArr[4] = fG5;
        fArr[5] = fG6;
        fArr[6] = fG7;
        fArr[7] = fG8;
        fArr[8] = fG9;
        fArr[9] = fG10;
        fArr[10] = fG11;
        fArr[11] = fG12;
        fArr[12] = fG13;
        fArr[13] = fG14;
        fArr[14] = fG15;
        fArr[15] = fG16;
    }

    public static final void r(b1 b1Var, int i4) {
        Object next;
        Iterator<T> it = b1Var.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((b1.k0) ((Map.Entry) next).getKey()).f406e == i4) {
                    break;
                }
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && entry.getValue() != null) {
            throw new ClassCastException();
        }
    }

    public static final String s(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }
}
