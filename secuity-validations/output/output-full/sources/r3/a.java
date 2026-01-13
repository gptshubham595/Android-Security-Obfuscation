package r3;

import a1.d;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Process;
import android.text.Layout;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import b.x;
import b1.b0;
import b4.r;
import c1.m1;
import com.example.sample.R;
import d3.n;
import h2.l;
import h3.b;
import h3.e;
import h3.f;
import h3.h;
import h3.i;
import h3.j;
import i.v;
import j3.c;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import l1.g0;
import m2.s;
import p3.g;
import p3.q;
import v.b2;
import v.f2;
import v.r1;
import v.y;
import w3.m;
import w3.p;
import w3.u;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f2655a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Method f2656b;

    public a() {
        new ConcurrentHashMap();
    }

    public static final l2.a A(View view) {
        l2.a aVar = (l2.a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        l2.a aVar2 = new l2.a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static final long B(d dVar) {
        DragEvent dragEvent = (DragEvent) dVar.f37e;
        float x4 = dragEvent.getX();
        float y4 = dragEvent.getY();
        return (Float.floatToRawIntBits(x4) << 32) | (Float.floatToRawIntBits(y4) & 4294967295L);
    }

    public static int C(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 32) {
            return 5;
        }
        if (i4 == 64) {
            return 6;
        }
        if (i4 == 128) {
            return 7;
        }
        if (i4 == 256) {
            return 8;
        }
        if (i4 == 512) {
            return 9;
        }
        throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i4);
    }

    public static h3.d D(h3.d dVar) {
        g.e(dVar, "<this>");
        c cVar = dVar instanceof c ? (c) dVar : null;
        if (cVar == null || (dVar = cVar.f1846f) != null) {
            return dVar;
        }
        f fVar = (f) cVar.j().c(e.f1456d);
        h3.d fVar2 = fVar != null ? new b4.f((p) fVar, cVar) : cVar;
        cVar.f1846f = fVar2;
        return fVar2;
    }

    public static List E(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        g.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static i F(h3.g gVar, h hVar) {
        g.e(hVar, "key");
        return g.a(gVar.getKey(), hVar) ? j.f1457d : gVar;
    }

    public static i G(h3.g gVar, i iVar) {
        g.e(iVar, "context");
        return iVar == j.f1457d ? gVar : (i) iVar.s(gVar, b.f1452g);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168 A[PHI: r20 r21 r22 r23 r24 r25 r26 r27
      0x0168: PHI (r20v6 i0.d) = (r20v5 i0.d), (r20v7 i0.d) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r21v6 boolean) = (r21v5 boolean), (r21v7 boolean) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r22v11 k1.a) = (r22v10 k1.a), (r22v12 k1.a) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r23v6 i0.m) = (r23v5 i0.m), (r23v7 i0.m) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r24v6 java.lang.Boolean) = (r24v5 java.lang.Boolean), (r24v7 java.lang.Boolean) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r25v6 boolean) = (r25v5 boolean), (r25v7 boolean) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r26v6 java.lang.Integer) = (r26v5 java.lang.Integer), (r26v7 java.lang.Integer) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r27v12 l1.e) = (r27v11 l1.e), (r27v13 l1.e) binds: [B:10:0x004c, B:62:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void H(android.view.ViewStructure r37, b1.k0 r38, android.view.autofill.AutofillId r39, java.lang.String r40, j1.a r41) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.a.H(android.view.ViewStructure, b1.k0, android.view.autofill.AutofillId, java.lang.String, j1.a):void");
    }

    public static final void I(Object[] objArr, int i4, int i5) {
        g.e(objArr, "<this>");
        while (i4 < i5) {
            objArr[i4] = null;
            i4++;
        }
    }

    public static int J(float f4) {
        if (Float.isNaN(f4)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f4);
    }

    public static final Object L(r rVar, r rVar2, o3.e eVar) throws Throwable {
        Object mVar;
        Object objN;
        try {
            q.b(2, eVar);
            mVar = eVar.g(rVar2, rVar);
        } catch (Throwable th) {
            mVar = new m(th, false);
        }
        i3.a aVar = i3.a.f1753d;
        if (mVar == aVar || (objN = rVar.N(mVar)) == u.f3719e) {
            return aVar;
        }
        if (objN instanceof m) {
            throw ((m) objN).f3690a;
        }
        return u.m(objN);
    }

    public static final void M(Object obj) throws Throwable {
        if (obj instanceof d3.j) {
            throw ((d3.j) obj).f1054d;
        }
    }

    public static String N(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        if (Float.intBitsToFloat(i4) == Float.intBitsToFloat(i5)) {
            return "CornerRadius.circular(" + O(Float.intBitsToFloat(i4)) + ')';
        }
        return "CornerRadius.elliptical(" + O(Float.intBitsToFloat(i4)) + ", " + O(Float.intBitsToFloat(i5)) + ')';
    }

    public static final String O(float f4) {
        if (Float.isNaN(f4)) {
            return "NaN";
        }
        if (Float.isInfinite(f4)) {
            return f4 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f5 = f4 * fPow;
        int i4 = (int) f5;
        if (f5 - i4 >= 0.5f) {
            i4++;
        }
        float f6 = i4 / fPow;
        return iMax > 0 ? String.valueOf(f6) : String.valueOf((int) f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [g0.i] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static final ArrayList P(b2 b2Var, int i4, Integer num) {
        ?? iVar = new g0.i(b2Var);
        int iQ = b2Var.q(i4);
        v.a aVarA = b2Var.a(i4);
        while (i4 >= 0) {
            iVar.b(b2Var.f3140a.f(i4), num);
            if (iQ >= 0) {
                v.a aVar = aVarA;
                aVarA = b2Var.a(iQ);
                i4 = iQ;
                iQ = b2Var.q(iQ);
                num = aVar;
            } else {
                i4 = iQ;
                num = aVarA;
            }
        }
        return iVar.f1313a;
    }

    public static Object Q(o3.e eVar, Object obj, h3.d dVar) {
        g.e(eVar, "<this>");
        i iVarJ = dVar.j();
        Object dVar2 = iVarJ == j.f1457d ? new i3.d(dVar) : new i3.e(dVar, iVarJ);
        q.b(2, eVar);
        return eVar.g(obj, dVar2);
    }

    public static final void a(String str, h0.m mVar, g0 g0Var, int i4, boolean z4, int i5, int i6, v.q qVar, int i7) {
        int i8;
        g0 g0Var2;
        int i9;
        boolean z5;
        qVar.U(-1186827822);
        if ((i7 & 6) == 0) {
            i8 = (qVar.d(str) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= qVar.d(mVar) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            g0Var2 = g0Var;
            i8 |= qVar.d(g0Var2) ? 256 : 128;
        } else {
            g0Var2 = g0Var;
        }
        if ((i7 & 3072) == 0) {
            i8 |= qVar.f(null) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 = i4;
            i8 |= qVar.c(i9) ? 16384 : 8192;
        } else {
            i9 = i4;
        }
        if ((196608 & i7) == 0) {
            z5 = z4;
            i8 |= qVar.e(z5) ? 131072 : 65536;
        } else {
            z5 = z4;
        }
        if ((1572864 & i7) == 0) {
            i8 |= qVar.c(i5) ? 1048576 : 524288;
        }
        if ((12582912 & i7) == 0) {
            i8 |= qVar.c(i6) ? 8388608 : 4194304;
        }
        if (((i8 | 100663296) & 38347923) == 38347922 && qVar.y()) {
            qVar.P();
        } else {
            if (i6 <= 0 || i5 <= 0) {
                throw new IllegalArgumentException(("both minLines " + i6 + " and maxLines " + i5 + " must be greater than zero").toString());
            }
            if (i6 > i5) {
                throw new IllegalArgumentException(b1.c.e("minLines ", i6, " must be less than or equal to maxLines ", i5).toString());
            }
            if (qVar.h(q.b.f2535a) != null) {
                throw new ClassCastException();
            }
            qVar.T(-1588686502);
            qVar.n(false);
            qVar.T(-1587866335);
            h0.m mVarC = androidx.compose.ui.graphics.a.a(mVar, 0.0f, null, 131071).c(new TextStringSimpleElement(str, g0Var2, (o1.e) qVar.h(m1.f769k), i9, z5, i5, i6));
            qVar.n(false);
            int iHashCode = Long.hashCode(qVar.T);
            qVar.T(439770924);
            h0.m mVarZ = a.a.z(qVar, mVarC);
            qVar.p();
            v.m1 m1VarJ = qVar.j();
            b1.i.f394a.getClass();
            b0 b0Var = b1.h.f387b;
            qVar.Q(125, null, 2, null);
            qVar.f3314r = true;
            if (qVar.S) {
                qVar.i(b0Var);
            } else {
                qVar.e0();
            }
            y.n(o.c.f2351a, b1.h.f390e, qVar);
            y.n(m1VarJ, b1.h.f389d, qVar);
            y.n(mVarZ, b1.h.f388c, qVar);
            b1.g gVar = b1.h.f391f;
            if (qVar.S || !g.a(qVar.J(), Integer.valueOf(iHashCode))) {
                qVar.b0(Integer.valueOf(iHashCode));
                qVar.b(Integer.valueOf(iHashCode), gVar);
            }
            qVar.n(true);
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new o.a(str, mVar, g0Var, i4, z4, i5, i6, i7);
        }
    }

    public static final void b(h0.m mVar, v.q qVar, final int i4, final int i5) {
        final h0.m mVar2;
        int i6;
        qVar.U(1636475166);
        int i7 = i5 & 2;
        if (i7 != 0) {
            i6 = i4 | 48;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            i6 = i4 | (qVar.d(mVar2) ? 32 : 16);
        }
        if ((i6 & 19) == 18 && qVar.y()) {
            qVar.P();
        } else {
            if (i7 != 0) {
                mVar2 = h0.j.f1353a;
            }
            s.b0.b("Hello Android!", mVar2, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, qVar, i6 & 112);
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new o3.e(i4, i5) { // from class: b3.d

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f588e;

                {
                    this.f588e = i5;
                }

                @Override // o3.e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iP = y.p(7);
                    r3.a.b(this.f587d, (v.q) obj, iP, this.f588e);
                    return n.f1059a;
                }
            };
        }
    }

    public static final m0.d c(float f4, float f5, float f6, float f7, long j4) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2));
        return new m0.d(f4, f5, f6, f7, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final int d(float[] fArr) {
        int i4 = 0;
        if (fArr.length < 16) {
            return 0;
        }
        int i5 = (fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0;
        if (fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) {
            i4 = 1;
        }
        return (i5 << 1) | i4;
    }

    public static final boolean e(long j4) {
        return !o1.b.j(j4, 9223372034707292159L);
    }

    public static final String f(Object[] objArr, int i4, int i5, e3.g gVar) {
        StringBuilder sb = new StringBuilder((i5 * 3) + 2);
        sb.append("[");
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i4 + i6];
            if (obj == gVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        g.d(string, "toString(...)");
        return string;
    }

    public static void g(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        g.e(th, "<this>");
        g.e(th2, "exception");
        if (th != th2) {
            Integer num = m3.a.f2243a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = l3.a.f2060a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [g0.i] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [v.a] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Integer] */
    public static final List i(f2 f2Var, Integer num, int i4, Integer num2) {
        int iD;
        i.b0 b0Var;
        if (f2Var.f3219w || f2Var.p() == 0) {
            return e3.u.f1130d;
        }
        ?? iVar = new g0.i(f2Var);
        if (num2 != null) {
            iD = num2.intValue();
        } else {
            iD = f2Var.f3218v;
            if (iD < 0) {
                iD = f2Var.D(f2Var.f3198b, i4);
            }
        }
        if (num == 0) {
            int iM = f2Var.f3205i - f2Var.M(f2Var.f3198b, f2Var.r(i4));
            v vVar = f2Var.f3215s;
            num = Integer.valueOf(iM + ((vVar == null || (b0Var = (i.b0) vVar.b(i4)) == null) ? 0 : b0Var.f1471b));
        }
        while (i4 >= 0) {
            iVar.b(f2Var.N(i4), num);
            num = f2Var.b(i4);
            if (iD >= 0) {
                int i5 = iD;
                iD = f2Var.D(f2Var.f3198b, iD);
                i4 = i5;
            } else {
                i4 = iD;
            }
        }
        return iVar.f1313a;
    }

    public static final Bundle j(d3.h... hVarArr) {
        Bundle bundle = new Bundle(hVarArr.length);
        for (d3.h hVar : hVarArr) {
            String str = (String) hVar.f1052d;
            Object obj = hVar.f1053e;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                g.b(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static void k(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(b1.c.e("fromIndex: ", i4, " > toIndex: ", i5));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + i6);
    }

    public static int l(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static s m(Context context) {
        ProviderInfo providerInfo;
        f2.c cVar;
        ApplicationInfo applicationInfo;
        a2.b cVar2 = Build.VERSION.SDK_INT >= 28 ? new m2.c(14) : new a2.b(14);
        PackageManager packageManager = context.getPackageManager();
        a.a.j(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            cVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrI = cVar2.i(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrI) {
                    arrayList.add(signature.toByteArray());
                }
                cVar = new f2.c(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e4) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e4);
            }
        }
        if (cVar == null) {
            return null;
        }
        return new s(new m2.r(context, cVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h3.d n(h3.d dVar, h3.d dVar2, o3.e eVar) {
        g.e(eVar, "<this>");
        if (eVar instanceof j3.a) {
            return ((j3.a) eVar).i(dVar2, dVar);
        }
        i iVarJ = dVar2.j();
        return iVarJ == j.f1457d ? new i3.b(dVar2, dVar, eVar) : new i3.c(dVar2, iVarJ, eVar, dVar);
    }

    public static final d3.j o(Throwable th) {
        g.e(th, "exception");
        return new d3.j(th);
    }

    public static boolean r(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        int i4 = h2.m.f1406a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = l.f1401d;
        l lVar = (l) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (lVar == null) {
            lVar = new l();
            lVar.f1402a = null;
            lVar.f1403b = null;
            lVar.f1404c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, lVar);
        }
        WeakReference weakReference2 = lVar.f1404c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        lVar.f1404c = new WeakReference(keyEvent);
        if (lVar.f1403b == null) {
            lVar.f1403b = new SparseArray();
        }
        SparseArray sparseArray = lVar.f1403b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public static final boolean s(long j4, long j5) {
        return j4 == j5;
    }

    public static final Integer u(b2 b2Var, v.u uVar, int i4, int i5) {
        Integer numU;
        int[] iArr = b2Var.f3141b;
        while (true) {
            if (i4 >= i5) {
                return null;
            }
            int i6 = iArr[(i4 * 5) + 3] + i4;
            if (b2Var.j(i4) && b2Var.i(i4) == 206 && g.a(b2Var.p(iArr, i4), v.s.f3347e)) {
                Object objH = b2Var.h(i4, 0);
                v.n nVar = objH instanceof v.n ? (v.n) objH : null;
                if (nVar != null && nVar.f3270d.equals(uVar)) {
                    return Integer.valueOf(i4);
                }
            }
            if (b2Var.d(i4) && (numU = u(b2Var, uVar, i4 + 1, i6)) != null) {
                return Integer.valueOf(numU.intValue());
            }
            i4 = i6;
        }
    }

    public static final String v(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static h3.g w(h3.g gVar, h hVar) {
        g.e(hVar, "key");
        if (g.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static final float x(Layout layout, int i4, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i4);
        m1.j jVar = m1.l.f2184a;
        if (layout.getEllipsisCount(i4) <= 0 || layout.getParagraphDirection(i4) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment == null ? -1 : n1.d.f2316a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float y(Layout layout, int i4, Paint paint) {
        float width;
        float width2;
        m1.j jVar = m1.l.f2184a;
        if (layout.getEllipsisCount(i4) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i4) != -1 || layout.getWidth() >= layout.getLineRight(i4)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i4) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment != null ? n1.d.f2316a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static Set z() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public abstract void K(x xVar, x xVar2, Window window, View view, boolean z4, boolean z5);

    public abstract Typeface p(Context context, f2.d[] dVarArr);

    public Typeface q(Context context, InputStream inputStream) {
        File file;
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            file = null;
        } else {
            String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
            for (int i4 = 0; i4 < 100; i4++) {
                file = new File(cacheDir, str + i4);
                if (file.createNewFile()) {
                    break;
                }
            }
            file = null;
        }
        if (file == null) {
            return null;
        }
        try {
            if (a.a.n(file, inputStream)) {
                return Typeface.createFromFile(file.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            file.delete();
        }
    }

    public f2.d t(f2.d[] dVarArr) {
        f2.d dVar = null;
        int i4 = Integer.MAX_VALUE;
        for (f2.d dVar2 : dVarArr) {
            int iAbs = (dVar2.f1264d ? 1 : 0) + (Math.abs(dVar2.f1263c - 400) * 2);
            if (dVar == null || i4 > iAbs) {
                dVar = dVar2;
                i4 = iAbs;
            }
        }
        return dVar;
    }

    public void h(Window window) {
    }
}
