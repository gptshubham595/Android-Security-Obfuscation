package p3;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class q {
    public static Map a(Object obj) {
        if ((obj instanceof q3.a) && !(obj instanceof q3.c)) {
            e(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e4) {
            g.h(e4, q.class.getName());
            throw e4;
        }
    }

    public static void b(int i4, Object obj) {
        if (obj == null || c(i4, obj)) {
            return;
        }
        e(obj, "kotlin.jvm.functions.Function" + i4);
        throw null;
    }

    public static boolean c(int i4, Object obj) {
        int iC;
        if (obj instanceof d3.c) {
            if (obj instanceof e) {
                iC = ((e) obj).c();
            } else if (obj instanceof o3.a) {
                iC = 0;
            } else if (obj instanceof o3.c) {
                iC = 1;
            } else if (obj instanceof o3.e) {
                iC = 2;
            } else if (obj instanceof o3.f) {
                iC = 3;
            } else if (obj instanceof o3.g) {
                iC = 4;
            } else {
                boolean z4 = obj instanceof d0.b;
                iC = z4 ? 5 : z4 ? 6 : z4 ? 7 : z4 ? 8 : z4 ? 9 : z4 ? 10 : z4 ? 11 : z4 ? 13 : z4 ? 14 : z4 ? 15 : z4 ? 16 : z4 ? 17 : z4 ? 18 : z4 ? 19 : z4 ? 20 : z4 ? 21 : -1;
            }
            if (iC == i4) {
                return true;
            }
        }
        return false;
    }

    public static final e3.b d(Object[] objArr) {
        g.e(objArr, "array");
        return new e3.b(objArr);
    }

    public static void e(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        g.h(classCastException, q.class.getName());
        throw classCastException;
    }
}
