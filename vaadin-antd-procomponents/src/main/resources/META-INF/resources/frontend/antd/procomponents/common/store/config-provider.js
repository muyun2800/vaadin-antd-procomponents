// 任意纯 JS 文件
import { useLocaleStore } from './locale-store';
import { useThemeStore } from './theme-store';




import zhCN from 'antd/es/locale/zh_CN';
import enUS from 'antd/es/locale/en_US';


(function (window) {
    // 确保命名空间存在
    window.vaadin = window.vaadin || {};
    window.vaadin.antd = window.vaadin.antd || {};
    // 挂载到全局命名空间
    if (!window.vaadin.antd.configprovider) {
        window.vaadin.antd.configprovider = {
            // locale 
            setLocaleName: function (newLocaleName) {
                if (newLocaleName == 'en_US') {
                    useLocaleStore.setState({ locale: enUS });
                }
                // 默认中文
                else {
                    useLocaleStore.setState({ locale: zhCN });
                }
            },
            // theme
            setTheme: function (newTheme) {
                //console.log("newTheme:", newTheme);
                useThemeStore.setState({ theme: newTheme });
            },
        };
    }
})(window);



