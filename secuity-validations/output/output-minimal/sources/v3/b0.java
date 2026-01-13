package v3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class b0 {
    public z3.b b(Class cls) {
        return new f(cls);
    }

    public z3.c c(Class cls, String str) {
        return new s(cls, str);
    }

    public String f(j jVar) {
        String string = jVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String g(o oVar) {
        return f(oVar);
    }

    public z3.d a(k kVar) {
        return kVar;
    }

    public z3.e d(p pVar) {
        return pVar;
    }

    public z3.f e(t tVar) {
        return tVar;
    }
}
