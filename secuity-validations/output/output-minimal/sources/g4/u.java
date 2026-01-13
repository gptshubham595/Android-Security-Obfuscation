package g4;

import c4.k1;
import h4.z;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class u {
    public static final void b(final r rVar, m3.g gVar) {
        if (((Number) gVar.z(0, new u3.p() { // from class: g4.t
            @Override // u3.p
            public final Object f(Object obj, Object obj2) {
                return Integer.valueOf(u.c(rVar, ((Integer) obj).intValue(), (g.b) obj2));
            }
        })).intValue() == rVar.f2356r) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + rVar.f2355q + ",\n\t\tbut emission happened in " + gVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(r rVar, int i5, g.b bVar) {
        g.c key = bVar.getKey();
        g.b bVarA = rVar.f2355q.a(key);
        if (key != k1.f1445c) {
            if (bVar != bVarA) {
                return Integer.MIN_VALUE;
            }
            return i5 + 1;
        }
        k1 k1Var = (k1) bVarA;
        v3.n.c(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        k1 k1VarD = d((k1) bVar, k1Var);
        if (k1VarD == k1Var) {
            return k1Var == null ? i5 : i5 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + k1VarD + ", expected child of " + k1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final k1 d(k1 k1Var, k1 k1Var2) {
        while (k1Var != null) {
            if (k1Var == k1Var2 || !(k1Var instanceof z)) {
                return k1Var;
            }
            k1Var = ((z) k1Var).a0();
        }
        return null;
    }
}
