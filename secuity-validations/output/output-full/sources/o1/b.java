package o1;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.Trace;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.View;
import android.window.BackEvent;
import androidx.lifecycle.q0;
import com.example.sample.R;
import i.f0;
import i.g0;
import i.m0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import w.l0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static long f2420a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f2421b;

    public static final w1.e a(Context context) {
        float f4 = context.getResources().getConfiguration().fontScale;
        float f5 = context.getResources().getDisplayMetrics().density;
        x1.a aVarA = x1.b.a(f4);
        if (aVarA == null) {
            aVarA = new w1.j(f4);
        }
        return new w1.e(f5, f4, aVarA);
    }

    public static final long b(int i4, int i5) {
        return (i5 & 4294967295L) | (i4 << 32);
    }

    public static final t2.b c(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new t2.b(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }

    public static final void d(f0 f0Var, Object obj, Object obj2) {
        int iF = f0Var.f(obj);
        boolean z4 = iF < 0;
        Object obj3 = z4 ? null : f0Var.f1501c[iF];
        if (obj3 != null) {
            if (obj3 instanceof g0) {
                ((g0) obj3).a(obj2);
            } else if (obj3 != obj2) {
                g0 g0Var = new g0();
                g0Var.a(obj3);
                g0Var.a(obj2);
                obj2 = g0Var;
            }
            obj2 = obj3;
        }
        if (!z4) {
            f0Var.f1501c[iF] = obj2;
            return;
        }
        int i4 = ~iF;
        f0Var.f1500b[i4] = obj;
        f0Var.f1501c[i4] = obj2;
    }

    public static void e(StringBuilder sb, Object obj, o3.c cVar) {
        if (cVar != null) {
            sb.append((CharSequence) cVar.h(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static void f(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static f0 g() {
        long[] jArr = m0.f1552a;
        return new f0();
    }

    public static q0 h(Class cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                p3.g.b(objNewInstance);
                return (q0) objNewInstance;
            } catch (IllegalAccessException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            } catch (InstantiationException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            }
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        }
    }

    public static final boolean i(long j4, long j5) {
        return j4 == j5;
    }

    public static final boolean j(long j4, long j5) {
        return j4 == j5;
    }

    public static final v2.e k(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            v2.e eVar = tag instanceof v2.e ? (v2.e) tag : null;
            if (eVar != null) {
                return eVar;
            }
            Object objU = a.a.u(view);
            view = objU instanceof View ? (View) objU : null;
        }
        return null;
    }

    public static final int l(l lVar, int i4) {
        boolean z4 = p3.g.f(lVar.f2434d, l.f2431e.f2434d) >= 0;
        boolean z5 = i4 == 1;
        if (z5 && z4) {
            return 3;
        }
        if (z4) {
            return 1;
        }
        return z5 ? 2 : 0;
    }

    public static final int m(int i4, int i5) {
        return (i4 >> i5) & 31;
    }

    public static boolean n() {
        if (Build.VERSION.SDK_INT >= 29) {
            return z2.a.a();
        }
        try {
            if (f2421b == null) {
                f2420a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f2421b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f2421b.invoke(null, Long.valueOf(f2420a))).booleanValue();
        } catch (Exception e4) {
            if (!(e4 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e4);
                return false;
            }
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static u3.e o(o3.e eVar) {
        u3.e eVar2 = new u3.e();
        eVar2.f3126f = r3.a.n(eVar2, eVar2, eVar);
        return eVar2;
    }

    public static final long p(long j4, long j5) {
        return ((((int) (j4 >> 32)) - ((int) (j5 >> 32))) << 32) | ((((int) (j4 & 4294967295L)) - ((int) (j5 & 4294967295L))) & 4294967295L);
    }

    public static final long q(long j4, long j5) {
        return ((((int) (j4 >> 32)) + ((int) (j5 >> 32))) << 32) | ((((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L))) & 4294967295L);
    }

    public static final boolean r(f0 f0Var, Object obj, Object obj2) {
        Object objG = f0Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof g0)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            f0Var.j(obj);
            return true;
        }
        g0 g0Var = (g0) objG;
        boolean zK = g0Var.k(obj2);
        if (zK && g0Var.g()) {
            f0Var.j(obj);
        }
        return zK;
    }

    public static final void s(f0 f0Var, Object obj) {
        boolean zG;
        long[] jArr = f0Var.f1499a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        Object obj2 = f0Var.f1500b[i7];
                        Object obj3 = f0Var.f1501c[i7];
                        if (obj3 instanceof g0) {
                            g0 g0Var = (g0) obj3;
                            g0Var.k(obj);
                            zG = g0Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            f0Var.k(i7);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public static final float t(long j4, float f4, w1.c cVar) {
        float fC;
        long jB = w1.k.b(j4);
        if (w1.l.a(jB, 4294967296L)) {
            if (cVar.i() <= 1.05d) {
                return cVar.v(j4);
            }
            fC = w1.k.c(j4) / w1.k.c(cVar.C(f4));
        } else {
            if (!w1.l.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = w1.k.c(j4);
        }
        return fC * f4;
    }

    public static final w1.h u(m0.c cVar) {
        return new w1.h(Math.round(cVar.f2137a), Math.round(cVar.f2138b), Math.round(cVar.f2139c), Math.round(cVar.f2140d));
    }

    public static final void v(Spannable spannable, long j4, w1.c cVar, int i4, int i5) {
        long jB = w1.k.b(j4);
        if (w1.l.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(r3.a.J(cVar.v(j4)), false), i4, i5, 33);
        } else if (w1.l.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(w1.k.c(j4)), i4, i5, 33);
        }
    }

    public static final void w(Spannable spannable, r1.b bVar, int i4, int i5) {
        if (bVar != null) {
            ArrayList arrayList = new ArrayList(e3.o.V(bVar));
            Iterator it = bVar.f2650d.iterator();
            while (it.hasNext()) {
                arrayList.add(((r1.a) it.next()).f2648a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i4, i5, 33);
        }
    }

    public static final void x(l0 l0Var, int i4, Object obj) {
        l0Var.f3608e[(l0Var.f3609f - l0Var.f3604a[l0Var.f3605b - 1].f3596b) + i4] = obj;
    }

    public static final void y(l0 l0Var, int i4, Object obj, int i5, Object obj2) {
        int i6 = l0Var.f3609f - l0Var.f3604a[l0Var.f3605b - 1].f3596b;
        Object[] objArr = l0Var.f3608e;
        objArr[i4 + i6] = obj;
        objArr[i6 + i5] = obj2;
    }

    public static final long z(long j4) {
        return (Float.floatToRawIntBits((int) (j4 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j4 >> 32)) << 32);
    }
}
