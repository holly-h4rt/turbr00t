package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserManager;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import java.io.File;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qk0 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final bu0 f12347;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final bu0 f12351;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final bu0 f12352;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final t80 f12353;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static t80 f12354;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final float[][] f12356 = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final float[][] f12355 = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final float[] f12357 = {95.047f, 100.0f, 108.883f};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final float[][] f12350 = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final long[] f12348 = {-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final double[] f12349 = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};

    static {
        Object obj = null;
        f12353 = new t80(obj, obj, obj, 21);
        byte b = 0;
        f12351 = new bu0(27, b);
        f12352 = new bu0(28, b);
        f12347 = new bu0(29, b);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.w63, java.lang.Object] */
    public static final ib2 O(z63 z63Var) {
        ?? obj = new Object();
        jy m9995 = y21.m9995(z63Var);
        m9995.getClass();
        y63 viewModelStore = z63Var.getViewModelStore();
        viewModelStore.getClass();
        p7 p7Var = new p7(viewModelStore, (w63) obj, m9995);
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(ib2.class);
        orCreateKotlinClass.getClass();
        return (ib2) p7Var.m8105(orCreateKotlinClass, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final Object m8551(iw1 iw1Var, String str, cx cxVar) {
        Object mo6173 = iw1Var.mo6173(str, new lx(9), cxVar);
        return mo6173 != ux.f14912 ? zw2.f17509 : mo6173;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final String m8552(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? dj2.m4850(lr.m6817(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [i.wy, java.lang.Object, i.qk0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, i.p91, i.qk0] */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static qk0 m8553(int i2, double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        if (length == 1) {
            i2 = 2;
        }
        if (i2 == 0) {
            return new bm1(dArr, dArr2);
        }
        if (i2 == 2) {
            double d = dArr[0];
            double[] dArr3 = dArr2[0];
            ?? obj = new Object();
            obj.f15940 = d;
            obj.f15939 = dArr3;
            return obj;
        }
        ?? obj2 = new Object();
        int length2 = dArr2[0].length;
        obj2.f11582 = new double[length2];
        obj2.f11583 = dArr;
        obj2.f11581 = dArr2;
        if (length2 <= 2) {
            return obj2;
        }
        for (int i3 = 0; i3 < length; i3++) {
            double d2 = dArr2[i3][0];
        }
        return obj2;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static int m8554(int i2, String str, boolean z, int i3) {
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (true ^ z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final boolean m8555(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    int i5 = i4 + 1;
                    if (i4 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt == '(') {
                        i3++;
                    } else if (charAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                        break;
                    }
                    i2++;
                    i4 = i5;
                } else if (i3 == 0) {
                    return y21.m9980(cj2.m3992(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final eb2 m8556(on1 on1Var) {
        String str;
        LinkedHashMap linkedHashMap = on1Var.f8038;
        ob2 ob2Var = (ob2) linkedHashMap.get(f12351);
        Bundle bundle = null;
        if (ob2Var != null) {
            z63 z63Var = (z63) linkedHashMap.get(f12352);
            if (z63Var != null) {
                Bundle bundle2 = (Bundle) linkedHashMap.get(f12347);
                String str2 = (String) linkedHashMap.get(ji.f7818);
                if (str2 != null) {
                    kb2 m6741 = ob2Var.getSavedStateRegistry().m6741();
                    hb2 hb2Var = m6741 instanceof hb2 ? (hb2) m6741 : null;
                    if (hb2Var == null) {
                        jk.m6318("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                        return null;
                    }
                    LinkedHashMap linkedHashMap2 = O(z63Var).f7199;
                    eb2 eb2Var = (eb2) linkedHashMap2.get(str2);
                    if (eb2Var != null) {
                        return eb2Var;
                    }
                    hb2Var.m5792();
                    Bundle bundle3 = hb2Var.f6563;
                    if (bundle3 != null && bundle3.containsKey(str2)) {
                        Bundle bundle4 = bundle3.getBundle(str2);
                        if (bundle4 == null) {
                            bundle4 = gi.m5582((ut1[]) Arrays.copyOf(new ut1[0], 0));
                        }
                        bundle3.remove(str2);
                        if (bundle3.isEmpty()) {
                            hb2Var.f6563 = null;
                        }
                        bundle = bundle4;
                    }
                    eb2 m5576 = gi.m5576(bundle, bundle2);
                    linkedHashMap2.put(str2, m5576);
                    return m5576;
                }
                str = "CreationExtras must have a value by `VIEW_MODEL_KEY`";
            } else {
                str = "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`";
            }
        } else {
            str = "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`";
        }
        jk.m6316(str);
        return null;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final void m8557(ob2 ob2Var) {
        d81 d81Var = ((n81) ob2Var.getLifecycle()).f10101;
        if (d81Var == d81.f4274 || d81Var == d81.f4276) {
            if (ob2Var.getSavedStateRegistry().m6741() == null) {
                hb2 hb2Var = new hb2(ob2Var.getSavedStateRegistry(), (z63) ob2Var);
                ob2Var.getSavedStateRegistry().m6743("androidx.lifecycle.internal.SavedStateHandlesProvider", hb2Var);
                ob2Var.getLifecycle().mo5099(new v22(hb2Var, 3));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Failed to enable `SavedStateHandle` for `" + ob2Var + "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `" + d81Var + "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.").toString());
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean m8558(String str, String str2) {
        if (y21.m9980(str, str2)) {
            return true;
        }
        return jj2.m6306(str, str2, false) && str.charAt((str.length() - str2.length()) - 1) == '.' && !re3.f12900.m7460(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [i.dd2, java.lang.Object, i.bx] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final void m8559(View view) {
        view.getClass();
        s63 s63Var = new s63(view, null);
        ?? obj = new Object();
        obj.f4368 = s63Var.create(obj, obj);
        while (obj.hasNext()) {
            View view2 = (View) obj.next();
            rw1 rw1Var = (rw1) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (rw1Var == null) {
                rw1Var = new rw1();
                view2.setTag(R.id.pooling_container_listener_holder_tag, rw1Var);
            }
            ArrayList arrayList = rw1Var.f13121;
            int m7320 = mr.m7320(arrayList);
            if (-1 < m7320) {
                arrayList.get(m7320).getClass();
                mw.m7332();
                return;
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final void m8560(StringBuilder sb, Class cls) {
        String str;
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            str = "V";
        } else if (cls.equals(Integer.TYPE)) {
            str = "I";
        } else if (cls.equals(Long.TYPE)) {
            str = "J";
        } else if (cls.equals(Short.TYPE)) {
            str = "S";
        } else if (cls.equals(Byte.TYPE)) {
            str = DataUsageInfo.BOTH;
        } else if (cls.equals(Boolean.TYPE)) {
            str = "Z";
        } else if (cls.equals(Character.TYPE)) {
            str = "C";
        } else if (cls.equals(Float.TYPE)) {
            str = "F";
        } else if (cls.equals(Double.TYPE)) {
            str = DataUsageInfo.DAY;
        } else {
            sb.append("L");
            String replace = cls.getName().replace('.', '/');
            replace.getClass();
            sb.append((CharSequence) replace);
            str = ";";
        }
        sb.append((CharSequence) str);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final a62 m8561(Throwable th) {
        th.getClass();
        return new a62(th);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static float m8562(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m8563(int i2, int i3, int i4) {
        return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int m8564(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m8565(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static qk0 m8566(String str) {
        int length = str.length();
        return length != 0 ? length != 1 ? length != 2 ? new mp(str) : new pp(str.charAt(0), str.charAt(1), 1) : new qp(str.charAt(0)) : np.f10332;
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static boolean m8567(int i2) {
        return (i2 & 32768) != 0;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static int m8568(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        if (f4 <= 0.008856452f) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f12357;
        return os.m7752(fArr[0] * f4, f3 * fArr[1], f4 * fArr[2]);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static void m8569(mi1 mi1Var) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) mi1Var.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                View currentFocus = mi1Var.getCurrentFocus();
                IBinder windowToken = currentFocus != null ? currentFocus.getWindowToken() : mi1Var.f9645.getWindowToken();
                if (windowToken != null) {
                    inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static String m8570(String str) {
        Uri parse = Uri.parse(str);
        return (("https".equals(parse.getScheme()) || "http".equals(parse.getScheme())) && parse.getHost() != null) ? parse.buildUpon().clearQuery().fragment(null).build().toString() : "";
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static Intent m8571(v7 v7Var, ComponentName componentName) {
        String m8572 = m8572(v7Var, componentName);
        if (m8572 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), m8572);
        return m8572(v7Var, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static String m8572(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static Intent m8573(v7 v7Var) {
        Intent parentActivityIntent = v7Var.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String m8572 = m8572(v7Var, v7Var.getComponentName());
            if (m8572 != null) {
                ComponentName componentName = new ComponentName(v7Var, m8572);
                try {
                    return m8572(v7Var, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static ColorStateList m8574(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        return (i3 < 28 || i3 > 31) ? context.getColorStateList(i2) : m8575(context, typedValue.data);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static ColorStateList m8575(Context context, int i2) {
        int m8594 = m8594(context, android.R.attr.textColorPrimary, 0);
        if (i2 == 0) {
            i2 = m8594;
        }
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{Color.argb(Math.round(Color.alpha(i2) * 0.4f), Color.red(i2), Color.green(i2), Color.blue(i2)), i2});
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static final pl2 m8576(n72 n72Var, String str, boolean z) {
        p72 mo6558 = n72Var.mo6558("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int m8489 = qe3.m8489(mo6558, "seqno");
            int m84892 = qe3.m8489(mo6558, "cid");
            int m84893 = qe3.m8489(mo6558, "name");
            int m84894 = qe3.m8489(mo6558, "desc");
            if (m8489 == -1 || m84892 == -1 || m84893 == -1 || m84894 == -1) {
                y21.m9972(mo6558, null);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (mo6558.mo6376()) {
                if (((int) mo6558.getLong(m84892)) >= 0) {
                    int i2 = (int) mo6558.getLong(m8489);
                    String text = mo6558.getText(m84893);
                    String str2 = mo6558.getLong(m84894) > 0 ? "DESC" : "ASC";
                    linkedHashMap.put(Integer.valueOf(i2), text);
                    linkedHashMap2.put(Integer.valueOf(i2), str2);
                }
            }
            List m6832 = lr.m6832(linkedHashMap.entrySet(), new i6(11));
            ArrayList arrayList = new ArrayList(nr.m7566(m6832, 10));
            Iterator it = m6832.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getValue());
            }
            List m6836 = lr.m6836(arrayList);
            List m68322 = lr.m6832(linkedHashMap2.entrySet(), new i6(12));
            ArrayList arrayList2 = new ArrayList(nr.m7566(m68322, 10));
            Iterator it2 = m68322.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
            }
            pl2 pl2Var = new pl2(m6836, lr.m6836(arrayList2), str, z);
            y21.m9972(mo6558, null);
            return pl2Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                y21.m9972(mo6558, th);
                throw th2;
            }
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static LinkedHashMap m8577(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String encodedQuery = Uri.parse(str).getEncodedQuery();
        if (encodedQuery != null && !encodedQuery.isEmpty()) {
            for (String str2 : encodedQuery.split("&", -1)) {
                int indexOf = str2.indexOf(61);
                String substring = indexOf < 0 ? str2 : str2.substring(0, indexOf);
                List list = (List) linkedHashMap.get(substring);
                if (list == null) {
                    list = new ArrayList();
                    linkedHashMap.put(substring, list);
                }
                list.add(str2);
            }
        }
        return linkedHashMap;
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static final List m8578(p72 p72Var) {
        int m8489 = qe3.m8489(p72Var, "id");
        int m84892 = qe3.m8489(p72Var, "seq");
        int m84893 = qe3.m8489(p72Var, Constants.MessagePayloadKeys.FROM);
        int m84894 = qe3.m8489(p72Var, "to");
        da1 m8490 = qe3.m8490();
        while (p72Var.mo6376()) {
            m8490.add(new ao0((int) p72Var.getLong(m8489), (int) p72Var.getLong(m84892), p72Var.getText(m84893), p72Var.getText(m84894)));
        }
        return lr.m6834(qe3.m8497(m8490));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ct m8579(String str) {
        int i2;
        int i3;
        String str2;
        boolean m6307 = jj2.m6307(str, "HTTP/1.", false);
        qz1 qz1Var = qz1.HTTP_1_0;
        qz1 qz1Var2 = qz1.HTTP_1_1;
        if (m6307) {
            i2 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                qz1Var = qz1Var2;
            }
            i3 = i2 + 3;
            if (str.length() < i3) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            Integer m6310 = jj2.m6310(str.substring(i2, i3));
            if (m6310 == null) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int intValue = m6310.intValue();
            if (str.length() <= i3) {
                str2 = "";
            } else {
                if (str.charAt(i3) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                str2 = str.substring(i2 + 4);
            }
            return new ct(qz1Var, intValue, str2);
        }
        if (jj2.m6307(str, "ICY ", false)) {
            i2 = 4;
            i3 = i2 + 3;
            if (str.length() < i3) {
            }
        } else {
            if (!jj2.m6307(str, "SOURCETABLE ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i2 = 12;
            qz1Var = qz1Var2;
            i3 = i2 + 3;
            if (str.length() < i3) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0099, code lost:
    
        if (r16 <= 0) goto L32;
     */
    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dx m8580(tw0 tw0Var, String str) {
        tw0 tw0Var2;
        long j;
        String str2;
        tw0Var.getClass();
        str.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        byte[] bArr = te3.f14049;
        char c = ';';
        int m9315 = te3.m9315(str, ';', 0, str.length());
        int m93152 = te3.m9315(str, '=', 0, m9315);
        if (m93152 != m9315) {
            String m9307 = te3.m9307(0, m93152, str);
            if (m9307.length() != 0 && te3.m9320(m9307) == -1) {
                String m93072 = te3.m9307(m93152 + 1, m9315, str);
                if (te3.m9320(m93072) == -1) {
                    int i2 = m9315 + 1;
                    int length = str.length();
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = true;
                    long j2 = 253402300799999L;
                    String str3 = null;
                    String str4 = null;
                    long j3 = -1;
                    String str5 = null;
                    while (true) {
                        if (i2 < length) {
                            int m93153 = te3.m9315(str, c, i2, length);
                            int m93154 = te3.m9315(str, '=', i2, m93153);
                            String m93073 = te3.m9307(i2, m93154, str);
                            String m93074 = m93154 < m93153 ? te3.m9307(m93154 + 1, m93153, str) : "";
                            if (m93073.equalsIgnoreCase("expires")) {
                                try {
                                    j2 = m8584(m93074.length(), m93074);
                                    z2 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                                i2 = m93153 + 1;
                                c = ';';
                            } else if (m93073.equalsIgnoreCase("max-age")) {
                                try {
                                    j3 = Long.parseLong(m93074);
                                } catch (NumberFormatException e) {
                                    Pattern compile = Pattern.compile("-?\\d+");
                                    compile.getClass();
                                    if (!compile.matcher(m93074).matches()) {
                                        throw e;
                                    }
                                    if (!jj2.m6307(m93074, "-", false)) {
                                        j3 = Long.MAX_VALUE;
                                    }
                                    j3 = Long.MIN_VALUE;
                                }
                            } else {
                                if (m93073.equalsIgnoreCase("domain")) {
                                    if (jj2.m6306(m93074, ".", false)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    String m8830 = re3.m8830(cj2.m4000(m93074, "."));
                                    if (m8830 == null) {
                                        throw new IllegalArgumentException();
                                    }
                                    str3 = m8830;
                                    z4 = false;
                                } else if (m93073.equalsIgnoreCase("path")) {
                                    str4 = m93074;
                                } else if (m93073.equalsIgnoreCase("secure")) {
                                    z3 = true;
                                } else if (m93073.equalsIgnoreCase("httponly")) {
                                    z = true;
                                } else if (m93073.equalsIgnoreCase("samesite")) {
                                    str5 = m93074;
                                }
                                i2 = m93153 + 1;
                                c = ';';
                            }
                        } else {
                            if (j3 == Long.MIN_VALUE) {
                                tw0Var2 = tw0Var;
                                j = Long.MIN_VALUE;
                            } else if (j3 != -1) {
                                long j4 = currentTimeMillis + (j3 <= 9223372036854775L ? j3 * 1000 : Long.MAX_VALUE);
                                if (j4 < currentTimeMillis || j4 > 253402300799999L) {
                                    tw0Var2 = tw0Var;
                                    j = 253402300799999L;
                                } else {
                                    tw0Var2 = tw0Var;
                                    j = j4;
                                }
                            } else {
                                tw0Var2 = tw0Var;
                                j = j2;
                            }
                            String str6 = tw0Var2.f14279;
                            if (str3 == null) {
                                str2 = str6;
                            } else if (m8558(str6, str3)) {
                                str2 = str3;
                            }
                            if (str6.length() == str2.length() || sz1.f13682.m9210(str2) != null) {
                                if (str4 == null || !jj2.m6307(str4, "/", false)) {
                                    String m9399 = tw0Var2.m9399();
                                    int m3984 = cj2.m3984(m9399, '/', 0, 6);
                                    str4 = m3984 != 0 ? m9399.substring(0, m3984) : "/";
                                }
                                return new dx(m9307, m93072, j, str2, str4, z3, z, z2, z4, str5);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.Map, java.lang.Object] */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static final void m8581(Context context) {
        LinkedHashMap linkedHashMap;
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            qb1 m8390 = qb1.m8390();
            String[] strArr = qc3.f12231;
            m8390.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(context.getNoBackupFilesDir(), "androidx.work.workdb");
            String[] strArr2 = qc3.f12231;
            int m6547 = kh1.m6547(strArr2.length);
            if (m6547 < 16) {
                m6547 = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m6547);
            for (String str : strArr2) {
                linkedHashMap2.put(new File(vs1.m9737(databasePath2.getPath(), str)), new File(vs1.m9737(file.getPath(), str)));
            }
            if (linkedHashMap2.isEmpty()) {
                ?? singletonMap = Collections.singletonMap(databasePath2, file);
                singletonMap.getClass();
                linkedHashMap = singletonMap;
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                linkedHashMap3.put(databasePath2, file);
                linkedHashMap = linkedHashMap3;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        qb1 m83902 = qb1.m8390();
                        String[] strArr3 = qc3.f12231;
                        file3.toString();
                        m83902.getClass();
                    }
                    file2.renameTo(file3);
                    file2.toString();
                    file3.toString();
                    qb1 m83903 = qb1.m8390();
                    String[] strArr4 = qc3.f12231;
                    m83903.getClass();
                }
            }
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static final Object m8582(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static List m8583(tw0 tw0Var, it0 it0Var) {
        tw0Var.getClass();
        it0Var.getClass();
        List m6153 = it0Var.m6153("Set-Cookie");
        int size = m6153.size();
        List list = null;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            dx m8580 = m8580(tw0Var, (String) m6153.get(i2));
            if (m8580 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m8580);
            }
        }
        if (arrayList != null) {
            list = Collections.unmodifiableList(arrayList);
            list.getClass();
        }
        return list == null ? xf0.f16260 : list;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static long m8584(int i2, String str) {
        int m8554 = m8554(0, str, false, i2);
        Matcher matcher = dx.f4704.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (m8554 < i2) {
            int m85542 = m8554(m8554 + 1, str, true, i2);
            matcher.region(m8554, m85542);
            if (i4 == -1 && matcher.usePattern(dx.f4704).matches()) {
                String group = matcher.group(1);
                group.getClass();
                i4 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                group2.getClass();
                i7 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                group3.getClass();
                i8 = Integer.parseInt(group3);
            } else if (i5 == -1 && matcher.usePattern(dx.f4703).matches()) {
                String group4 = matcher.group(1);
                group4.getClass();
                i5 = Integer.parseInt(group4);
            } else {
                if (i6 == -1) {
                    Pattern pattern = dx.f4706;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        group5.getClass();
                        Locale locale = Locale.US;
                        locale.getClass();
                        String lowerCase = group5.toLowerCase(locale);
                        lowerCase.getClass();
                        String pattern2 = pattern.pattern();
                        pattern2.getClass();
                        i6 = cj2.m3987(lowerCase, 0, 6, pattern2) / 4;
                    }
                }
                if (i3 == -1 && matcher.usePattern(dx.f4705).matches()) {
                    String group6 = matcher.group(1);
                    group6.getClass();
                    i3 = Integer.parseInt(group6);
                }
            }
            m8554 = m8554(m85542 + 1, str, false, i2);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601 || i6 == -1 || 1 > i5 || i5 >= 32 || i4 < 0 || i4 >= 24 || i7 < 0 || i7 >= 60 || i8 < 0 || i8 >= 60) {
            jk.m6316("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(ve3.f15213);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, i6 - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i7);
        gregorianCalendar.set(13, i8);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static float m8585(int i2) {
        float f = i2 / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static boolean m8586(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float m8587(qn1 qn1Var, qn1 qn1Var2, float f) {
        qn1Var.getClass();
        qn1Var2.getClass();
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f).toString());
        }
        Iterator it = b23.m3648(0, qn1Var.f12415).iterator();
        while (it.hasNext()) {
            int nextInt = ((q21) it).nextInt();
            float m8685 = qn1Var.m8685(nextInt);
            int i2 = nextInt + 1;
            float m86852 = qn1Var.m8685(i2 % qn1Var.f12415);
            if (m86852 < m8685) {
                if (f < m8685 && f > m86852) {
                }
                int i3 = i2 % qn1Var.f12415;
                float m5303 = f43.m5303(qn1Var.m8685(i3) - qn1Var.m8685(nextInt), 1.0f);
                return f43.m5303((f43.m5303(qn1Var2.m8685(i3) - qn1Var2.m8685(nextInt), 1.0f) * (m5303 >= 0.001f ? 0.5f : f43.m5303(f - qn1Var.m8685(nextInt), 1.0f) / m5303)) + qn1Var2.m8685(nextInt), 1.0f);
            }
            if (m8685 <= f && f <= m86852) {
                int i32 = i2 % qn1Var.f12415;
                float m53032 = f43.m5303(qn1Var.m8685(i32) - qn1Var.m8685(nextInt), 1.0f);
                return f43.m5303((f43.m5303(qn1Var2.m8685(i32) - qn1Var2.m8685(nextInt), 1.0f) * (m53032 >= 0.001f ? 0.5f : f43.m5303(f - qn1Var.m8685(nextInt), 1.0f) / m53032)) + qn1Var2.m8685(nextInt), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static boolean m8588(int i2) {
        int i3 = i2 & (-65537);
        if (i3 == 15 || i3 == 255) {
            return true;
        }
        if (i3 != 32768) {
            if (i3 != 32783) {
                if (i3 == 33023 || i3 == 0) {
                    return true;
                }
            } else if (Build.VERSION.SDK_INT > 29) {
                return true;
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static boolean m8589(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static double m8590(boolean z, long j, int i2) {
        if (-22 <= i2 && i2 <= 22 && Long.compare(j ^ Long.MIN_VALUE, -9214364837600034817L) <= 0) {
            double d = j;
            double[] dArr = f12349;
            double d2 = i2 < 0 ? d / dArr[-i2] : d * dArr[i2];
            return z ? -d2 : d2;
        }
        long j2 = f12348[i2 + 325];
        long j3 = ((i2 * 217706) >> 16) + 1087;
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(j);
        long j4 = mi0.m7272(j << numberOfLeadingZeros, j2).f8999;
        long j5 = j4 >>> 63;
        long j6 = j4 >>> ((int) (9 + j5));
        int i3 = numberOfLeadingZeros + ((int) (j5 ^ 1));
        long j7 = j4 & 511;
        if (j7 != 511 && (j7 != 0 || (3 & j6) != 1)) {
            long j8 = (j6 + 1) >>> 1;
            if (j8 >= 9007199254740992L) {
                i3--;
                j8 = 4503599627370496L;
            }
            long j9 = j8 & (-4503599627370497L);
            long j10 = j3 - i3;
            if (j10 >= 1 && j10 <= 2046) {
                return Double.longBitsToDouble(j9 | (j10 << 52) | (z ? Long.MIN_VALUE : 0L));
            }
        }
        return Double.NaN;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static final void m8591(qn1 qn1Var) {
        String m8684;
        String str;
        qn1Var.getClass();
        Boolean bool = Boolean.TRUE;
        float[] fArr = qn1Var.f12416;
        int i2 = qn1Var.f12415;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z = true;
            if (i4 >= i2) {
                break;
            }
            float f = fArr[i4];
            if (!bool.booleanValue() || 0.0f > f || f > 1.0f) {
                z = false;
            }
            bool = Boolean.valueOf(z);
            i4++;
        }
        if (bool.booleanValue()) {
            Iterable m3648 = b23.m3648(1, qn1Var.f12415);
            if (!(m3648 instanceof Collection) || !((Collection) m3648).isEmpty()) {
                Iterator it = m3648.iterator();
                while (true) {
                    q21 q21Var = (q21) it;
                    if (!q21Var.f11955) {
                        break;
                    }
                    int nextInt = q21Var.nextInt();
                    if (qn1Var.m8685(nextInt) < qn1Var.m8685(nextInt - 1) && (i3 = i3 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i3 <= 1) {
                return;
            }
            m8684 = qn1.m8684(qn1Var, 31);
            str = "FloatMapping - Progress wraps more than once: ";
        } else {
            m8684 = qn1.m8684(qn1Var, 31);
            str = "FloatMapping - Progress outside of range: ";
        }
        jk.m6317(str.concat(m8684));
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static float m8592() {
        return 18.418652f;
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static hs0 m8593(Context context, int i2, hs0 hs0Var) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            int ordinal = hs0Var.ordinal();
            int i3 = obtainStyledAttributes.getInt(0, ordinal != 1 ? ordinal != 2 ? 0 : 2 : 1);
            return i3 != 1 ? i3 != 2 ? hs0.f6834 : hs0.f6837 : hs0.f6835;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static int m8594(Context context, int i2, int i3) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            return obtainStyledAttributes.getColor(0, i3);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static Drawable m8595(Context context, int i2) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            return obtainStyledAttributes.getDrawable(0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static void m8596(float f, View view) {
        if (b7.f3011) {
            b7.m3677(view).m3680(f);
        } else {
            view.setAlpha(f);
        }
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static final void m8597(Object obj) {
        if (obj instanceof a62) {
            throw ((a62) obj).f2559;
        }
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static ColorStateList m8598(Context context, int i2, ColorStateList colorStateList) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            TypedValue peekValue = obtainStyledAttributes.peekValue(0);
            if (peekValue != null) {
                int i3 = peekValue.type;
                if (i3 < 28 || i3 > 31) {
                    ColorStateList colorStateList2 = obtainStyledAttributes.getColorStateList(0);
                    if (colorStateList2 != null) {
                        return colorStateList2;
                    }
                } else {
                    colorStateList = m8575(context, peekValue.data);
                }
            }
            obtainStyledAttributes.recycle();
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static boolean m8599(Context context, int i2, boolean z) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        try {
            return obtainStyledAttributes.getBoolean(0, z);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۖۚ */
    public abstract String mo3323();

    /* renamed from: ۦۖ۠ */
    public abstract void mo3324(p72 p72Var, Object obj);

    /* renamed from: ۦۖۤ */
    public int mo7305(CharSequence charSequence) {
        int i2 = 0;
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (mo7308(charSequence.charAt(i3))) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public void m8600(n72 n72Var, Object obj) {
        n72Var.getClass();
        if (obj != null) {
            p72 mo6558 = n72Var.mo6558(mo3323());
            try {
                mo3324(mo6558, obj);
                mo6558.mo6376();
                y21.m9972(mo6558, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    y21.m9972(mo6558, th);
                    throw th2;
                }
            }
        }
    }

    /* renamed from: ۦۗۛ */
    public abstract void mo3801(double d, double[] dArr);

    /* renamed from: ۦۗۜ */
    public abstract double[] mo3802();

    /* renamed from: ۦۗ۟ */
    public int mo7560(CharSequence charSequence) {
        return mo7561(charSequence, 0);
    }

    /* renamed from: ۦۗ۠ */
    public int mo7561(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        y21.m9974(i2, length);
        while (i2 < length) {
            if (mo7308(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: ۦۗۥ */
    public abstract void mo3803(double d, float[] fArr);

    /* renamed from: ۦۗۦ */
    public abstract double mo3804(double d);

    /* renamed from: ۦۗۧ */
    public abstract double mo3805(double d);

    /* renamed from: ۦۗۨ */
    public abstract void mo3806(double d, double[] dArr);

    /* renamed from: ۦۘۗ */
    public String mo7562(String str) {
        String str2 = str.toString();
        int mo7560 = mo7560(str2);
        if (mo7560 == -1) {
            return str2;
        }
        char[] charArray = str2.toCharArray();
        charArray[mo7560] = '.';
        while (true) {
            mo7560++;
            if (mo7560 >= charArray.length) {
                return new String(charArray);
            }
            if (mo7308(charArray[mo7560])) {
                charArray[mo7560] = '.';
            }
        }
    }

    /* renamed from: ۦۘۦ */
    public boolean mo7306(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!mo7308(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۘۧ */
    public boolean mo7307(CharSequence charSequence) {
        return mo7560(charSequence) == -1;
    }

    /* renamed from: ۦۘۨ */
    public abstract boolean mo7308(char c);
}
