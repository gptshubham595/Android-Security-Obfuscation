package e3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class n extends r3.a {
    public static ArrayList R(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new j(objArr, true));
    }

    public static int S(List list) {
        p3.g.e(list, "<this>");
        return list.size() - 1;
    }

    public static List T(Object... objArr) {
        if (objArr.length <= 0) {
            return u.f1130d;
        }
        List listAsList = Arrays.asList(objArr);
        p3.g.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static void U() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
