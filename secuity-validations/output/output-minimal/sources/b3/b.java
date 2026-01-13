package b3;

import a3.i;
import i3.p;
import i3.q;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import v.h0;
import v.s2;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f1372a;

    static {
        Object objA;
        s2 s2Var;
        try {
            p.a aVar = p.f2818m;
            ClassLoader classLoader = i.class.getClassLoader();
            n.b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            n.d(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof s2) {
                        s2Var = (s2) objInvoke;
                    }
                } else if (annotations[i5] instanceof i3.a) {
                    break;
                } else {
                    i5++;
                }
            }
            s2Var = null;
            objA = p.a(s2Var);
        } catch (Throwable th) {
            p.a aVar2 = p.f2818m;
            objA = p.a(q.a(th));
        }
        s2 s2VarJ = (s2) (p.c(objA) ? null : objA);
        if (s2VarJ == null) {
            s2VarJ = h0.j(new u3.a() { // from class: b3.a
                @Override // u3.a
                public final Object a() {
                    return b.b();
                }
            });
        }
        f1372a = s2VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i b() {
        throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
    }

    public static final s2 c() {
        return f1372a;
    }
}
