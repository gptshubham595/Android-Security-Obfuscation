package p;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2459a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f2460b;

    static {
        String str;
        int length = "H".length();
        if (length != 0) {
            int i4 = 1;
            if (length != 1) {
                StringBuilder sb = new StringBuilder("H".length() * 10);
                while (true) {
                    sb.append((CharSequence) "H");
                    if (i4 == 10) {
                        break;
                    } else {
                        i4++;
                    }
                }
                str = sb.toString();
                p3.g.b(str);
            } else {
                char cCharAt = "H".charAt(0);
                char[] cArr = new char[10];
                for (int i5 = 0; i5 < 10; i5++) {
                    cArr[i5] = cCharAt;
                }
                str = new String(cArr);
            }
        } else {
            str = "";
        }
        f2459a = str;
        f2460b = str + '\n' + str;
    }
}
