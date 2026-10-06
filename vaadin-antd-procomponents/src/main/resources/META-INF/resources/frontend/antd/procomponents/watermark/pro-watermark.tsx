import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';

import { WaterMark } from '@ant-design/pro-components';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';
class AntdProWatermarkElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [width, setWidth] = hooks.useState<number>('width');
        const [height, setHeight] = hooks.useState<number>('height');
        const [rotate, setRotate] = hooks.useState<number>('rotate');
        const [image, setImage] = hooks.useState<string>('image');
        const [zIndex, setZIndex] = hooks.useState<number>('zIndex');
        const [content, setContent] = hooks.useState<string>('content');
        const [fontColor, setFontColor] = hooks.useState<string>('fontColor');
        const [fontSize, setFontSize] = hooks.useState<number>('fontSize');
        const [markStyle, setMarkStyle] = hooks.useState<React.CSSProperties>('markStyle');
        const [markClassName, setMarkClassName] = hooks.useState<string>('markClassName');
        const [gapX, setGapX] = hooks.useState<number>('gapX');
        const [gapY, setGapY] = hooks.useState<number>('gapY');
        const [offsetLeft, setOffsetLeft] = hooks.useState<number>('offsetLeft');
        const [offsetTop, setOffsetTop] = hooks.useState<number>('offsetTop');

        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');
        // event

        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <WaterMark
        className={reactClassName}
        style={reactStyle}
        width={width}
        height={height}
        rotate={rotate}
        image={image}
        zIndex={zIndex}
        content={content}
        fontColor={fontColor}
        fontSize={fontSize}
        markStyle={markStyle}
        markClassName={markClassName}
        gapX={gapX}
        gapY={gapY}
        offsetLeft={offsetLeft}
        offsetTop={offsetTop}

        // reactNode
        // event
        >
        {contentWrapper}
        </WaterMark>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-watermark', AntdProWatermarkElement);
