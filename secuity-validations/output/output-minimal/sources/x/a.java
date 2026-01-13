package x;

import i.j0;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    public static final Object a(j0 j0Var) {
        if (j0Var.f()) {
            throw new NoSuchElementException("List is empty.");
        }
        int iD = j0Var.d() - 1;
        Object objC = j0Var.c(iD);
        j0Var.r(iD);
        return objC;
    }
}
